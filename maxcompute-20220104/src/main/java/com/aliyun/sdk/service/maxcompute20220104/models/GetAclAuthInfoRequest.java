// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link GetAclAuthInfoRequest} extends {@link RequestModel}
 *
 * <p>GetAclAuthInfoRequest</p>
 */
public class GetAclAuthInfoRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("actionType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String actionType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private java.util.List<String> body;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("objectType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String objectType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schemaName")
    private String schemaName;

    private GetAclAuthInfoRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.actionType = builder.actionType;
        this.body = builder.body;
        this.objectType = builder.objectType;
        this.schemaName = builder.schemaName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAclAuthInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return actionType
     */
    public String getActionType() {
        return this.actionType;
    }

    /**
     * @return body
     */
    public java.util.List<String> getBody() {
        return this.body;
    }

    /**
     * @return objectType
     */
    public String getObjectType() {
        return this.objectType;
    }

    /**
     * @return schemaName
     */
    public String getSchemaName() {
        return this.schemaName;
    }

    public static final class Builder extends Request.Builder<GetAclAuthInfoRequest, Builder> {
        private String projectName; 
        private String actionType; 
        private java.util.List<String> body; 
        private String objectType; 
        private String schemaName; 

        private Builder() {
            super();
        } 

        private Builder(GetAclAuthInfoRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.actionType = request.actionType;
            this.body = request.body;
            this.objectType = request.objectType;
            this.schemaName = request.schemaName;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The operation to be checked. Valid values: SELECT and DESCRIBE.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SELECT</p>
         */
        public Builder actionType(String actionType) {
            this.putQueryParameter("actionType", actionType);
            this.actionType = actionType;
            return this;
        }

        /**
         * <p>The array of object names for which permissions need to be checked. The objects in the array must belong to the same project, schema, and object type.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales_daily&quot;]</p>
         */
        public Builder body(java.util.List<String> body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        /**
         * <p>The object type to be checked. Valid values: TABLE, FUNCTION, and RESOURCE.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>TABLE</p>
         */
        public Builder objectType(String objectType) {
            this.putQueryParameter("objectType", objectType);
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>The name of the schema to which the object belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder schemaName(String schemaName) {
            this.putQueryParameter("schemaName", schemaName);
            this.schemaName = schemaName;
            return this;
        }

        @Override
        public GetAclAuthInfoRequest build() {
            return new GetAclAuthInfoRequest(this);
        } 

    } 

}
