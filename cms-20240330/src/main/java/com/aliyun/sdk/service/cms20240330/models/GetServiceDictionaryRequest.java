// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetServiceDictionaryRequest} extends {@link RequestModel}
 *
 * <p>GetServiceDictionaryRequest</p>
 */
public class GetServiceDictionaryRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("metaKeys")
    private java.util.Map<String, ?> metaKeys;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("metaType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String metaType;

    private GetServiceDictionaryRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.type = builder.type;
        this.metaKeys = builder.metaKeys;
        this.metaType = builder.metaType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetServiceDictionaryRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return metaKeys
     */
    public java.util.Map<String, ?> getMetaKeys() {
        return this.metaKeys;
    }

    /**
     * @return metaType
     */
    public String getMetaType() {
        return this.metaType;
    }

    public static final class Builder extends Request.Builder<GetServiceDictionaryRequest, Builder> {
        private String workspace; 
        private String type; 
        private java.util.Map<String, ?> metaKeys; 
        private String metaType; 

        private Builder() {
            super();
        } 

        private Builder(GetServiceDictionaryRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.type = request.type;
            this.metaKeys = request.metaKeys;
            this.metaType = request.metaType;
        } 

        /**
         * <p>The name of the CloudMonitor workspace to query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>custom-workspace</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The type of the observable instance. Only <code>apm</code> (application monitoring) is supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>apm</p>
         */
        public Builder type(String type) {
            this.putPathParameter("type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The metadata dictionary codes to query. The key of the object is the application ID (PID), and the value is a list of dictionary code strings to query for the application.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;app1&quot;:[&quot;exc1&quot;]}</p>
         */
        public Builder metaKeys(java.util.Map<String, ?> metaKeys) {
            this.putBodyParameter("metaKeys", metaKeys);
            this.metaKeys = metaKeys;
            return this;
        }

        /**
         * <p>The type of the dictionary to query. Valid values: <code>exception</code> (exception), <code>exceptionType</code> (exception type), <code>exceptionMessage</code> (exception message), <code>sql</code> (SQL statement), and <code>api</code> (API operation).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>exception</p>
         */
        public Builder metaType(String metaType) {
            this.putBodyParameter("metaType", metaType);
            this.metaType = metaType;
            return this;
        }

        @Override
        public GetServiceDictionaryRequest build() {
            return new GetServiceDictionaryRequest(this);
        } 

    } 

}
