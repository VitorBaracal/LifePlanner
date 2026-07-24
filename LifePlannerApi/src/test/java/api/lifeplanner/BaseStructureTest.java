package api.lifeplanner;

import api.lifeplanner.models.annotations.BaseFieldAnnotation;
import api.lifeplanner.models.enums.api.EnumTypeData;
import api.lifeplanner.models.enums.api.EnumTypeField;
import api.lifeplanner.models.exceptions.types.FailureException;
import api.lifeplanner.models.structures.base.BaseRequest;
import api.lifeplanner.models.structures.field.StructureBuilder;
import api.lifeplanner.models.structures.filters.BaseFilters;
import api.lifeplanner.models.structures.pagination.PaginationRequest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BaseStructureTest {

    @Test
    void validatesRequiredFieldsAndTimestamps() {
        TimestampRequest request = new TimestampRequest();

        FailureException missing = assertThrows(FailureException.class, request::validate);
        assertEquals("FEX00020", missing.getCode());

        request.createdAt = "2026-07-24T19:00:00";
        assertDoesNotThrow(request::validate);

        request.createdAt = "2026-02-30T19:00:00";
        FailureException nonexistentDate = assertThrows(FailureException.class, request::validate);
        assertEquals("FEX00024", nonexistentDate.getCode());
    }

    @Test
    void separatesEntityAndSharedDateFilters() {
        StructureBuilder.GroupedStructure structure =
            StructureBuilder.buildGrouped(FilterRequest.class);

        assertEquals(1, structure.entityFilters().size());
        assertEquals("id", structure.entityFilters().get(0).get("name"));
        assertEquals(8, structure.dateFilters().size());
    }

    @Test
    void normalizesPaginationLimits() {
        PaginationRequest pagination = new PaginationRequest();
        pagination.setCurrentPage(0);
        pagination.setRecordsPerPage(500);

        assertEquals(1, pagination.getCurrentPage());
        assertEquals(PaginationRequest.MAX_RECORDS, pagination.getRecordsPerPage());
    }

    private static final class TimestampRequest extends BaseRequest {

        @BaseFieldAnnotation(
            fieldName = EnumTypeField.CREATED_AT,
            type = EnumTypeData.TIMESTAMP,
            description = "Creation timestamp."
        )
        private String createdAt;
    }

    private static final class FilterRequest extends BaseFilters {

        @BaseFieldAnnotation(
            fieldName = EnumTypeField.ID,
            type = EnumTypeData.LONG,
            required = false,
            description = "Entity identifier."
        )
        private Long id;
    }
}
