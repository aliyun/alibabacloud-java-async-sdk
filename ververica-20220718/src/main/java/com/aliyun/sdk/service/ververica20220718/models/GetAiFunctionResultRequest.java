// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link GetAiFunctionResultRequest} extends {@link RequestModel}
 *
 * <p>GetAiFunctionResultRequest</p>
 */
public class GetAiFunctionResultRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("functionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String functionName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("requestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dt")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dt;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private GetAiFunctionResultRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.functionName = builder.functionName;
        this.requestId = builder.requestId;
        this.dt = builder.dt;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAiFunctionResultRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return functionName
     */
    public String getFunctionName() {
        return this.functionName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return dt
     */
    public String getDt() {
        return this.dt;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<GetAiFunctionResultRequest, Builder> {
        private String namespace; 
        private String functionName; 
        private String requestId; 
        private String dt; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(GetAiFunctionResultRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.functionName = request.functionName;
            this.requestId = request.requestId;
            this.dt = request.dt;
            this.workspace = request.workspace;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder namespace(String namespace) {
            this.putPathParameter("namespace", namespace);
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder functionName(String functionName) {
            this.putPathParameter("functionName", functionName);
            this.functionName = functionName;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder requestId(String requestId) {
            this.putPathParameter("requestId", requestId);
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder dt(String dt) {
            this.putQueryParameter("dt", dt);
            this.dt = dt;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder workspace(String workspace) {
            this.putHeaderParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public GetAiFunctionResultRequest build() {
            return new GetAiFunctionResultRequest(this);
        } 

    } 

}
