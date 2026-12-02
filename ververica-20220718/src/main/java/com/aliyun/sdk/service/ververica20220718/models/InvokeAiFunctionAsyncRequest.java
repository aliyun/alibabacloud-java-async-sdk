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
 * {@link InvokeAiFunctionAsyncRequest} extends {@link RequestModel}
 *
 * <p>InvokeAiFunctionAsyncRequest</p>
 */
public class InvokeAiFunctionAsyncRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("namespace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String namespace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("functionName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String functionName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("functionVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private String functionVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("inputs")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, String> inputs;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    private InvokeAiFunctionAsyncRequest(Builder builder) {
        super(builder);
        this.namespace = builder.namespace;
        this.functionName = builder.functionName;
        this.functionVersion = builder.functionVersion;
        this.inputs = builder.inputs;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static InvokeAiFunctionAsyncRequest create() {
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
     * @return functionVersion
     */
    public String getFunctionVersion() {
        return this.functionVersion;
    }

    /**
     * @return inputs
     */
    public java.util.Map<String, String> getInputs() {
        return this.inputs;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<InvokeAiFunctionAsyncRequest, Builder> {
        private String namespace; 
        private String functionName; 
        private String functionVersion; 
        private java.util.Map<String, String> inputs; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(InvokeAiFunctionAsyncRequest request) {
            super(request);
            this.namespace = request.namespace;
            this.functionName = request.functionName;
            this.functionVersion = request.functionVersion;
            this.inputs = request.inputs;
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
        public Builder functionVersion(String functionVersion) {
            this.putBodyParameter("functionVersion", functionVersion);
            this.functionVersion = functionVersion;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder inputs(java.util.Map<String, String> inputs) {
            this.putBodyParameter("inputs", inputs);
            this.inputs = inputs;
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
        public InvokeAiFunctionAsyncRequest build() {
            return new InvokeAiFunctionAsyncRequest(this);
        } 

    } 

}
