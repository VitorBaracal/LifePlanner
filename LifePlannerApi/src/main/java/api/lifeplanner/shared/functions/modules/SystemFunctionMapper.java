package api.lifeplanner.shared.functions.modules;

import api.lifeplanner.shared.annotations.FunctionAnnotation;
import api.lifeplanner.shared.annotations.ModuleAnnotation;
import api.lifeplanner.shared.enums.api.EnumTypeEndpoint;
import api.lifeplanner.shared.enums.modules.sys.EnumEntity;
import api.lifeplanner.shared.enums.modules.sys.EnumHttpMethod;
import api.lifeplanner.shared.enums.modules.sys.EnumModules;

/**
 * Created at: 26/08/2026
 * Author: Vitor Guimarães TI
 * Description: Function catalog mapper for the System (Sys) API module.
 */

@ModuleAnnotation(module = EnumModules.SYS)
public final class SystemFunctionMapper {

    private SystemFunctionMapper() { }

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_LOG,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.LOG,
        name = "List logs",
        description = "Allows listing system logs.",
        adminOnly = true
    )
    private static final String GET_LOG = EnumTypeEndpoint.GET_LOG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_TAG,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.TAG,
        name = "List tags",
        description = "Allows listing tags."
    )
    private static final String GET_TAG = EnumTypeEndpoint.GET_TAG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_TAG,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.TAG,
        name = "Create tag",
        description = "Allows creating tags."
    )
    private static final String POST_TAG = EnumTypeEndpoint.POST_TAG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.PUT_TAG,
        httpMethod = EnumHttpMethod.PUT,
        entity = EnumEntity.TAG,
        name = "Update tag",
        description = "Allows updating tags."
    )
    private static final String PUT_TAG = EnumTypeEndpoint.PUT_TAG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.DELETE_TAG,
        httpMethod = EnumHttpMethod.DELETE,
        entity = EnumEntity.TAG,
        name = "Delete tag",
        description = "Allows deleting tags."
    )
    private static final String DELETE_TAG = EnumTypeEndpoint.DELETE_TAG;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.GET_FUNCTION,
        httpMethod = EnumHttpMethod.GET,
        entity = EnumEntity.FUNCTION,
        name = "List functions",
        description = "Allows listing the function catalog.",
        adminOnly = true
    )
    private static final String GET_FUNCTION = EnumTypeEndpoint.GET_FUNCTION;

    @FunctionAnnotation(
        endpoint = EnumTypeEndpoint.POST_FUNCTION,
        httpMethod = EnumHttpMethod.POST,
        entity = EnumEntity.FUNCTION,
        name = "Sync functions",
        description = "Allows upserting function catalog rows from mappers.",
        adminOnly = true
    )
    private static final String POST_FUNCTION = EnumTypeEndpoint.POST_FUNCTION;
}
