// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link CreateThreadRequest} extends {@link RequestModel}
 *
 * <p>CreateThreadRequest</p>
 */
public class CreateThreadRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("attributes")
    private java.util.Map<String, String> attributes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("variables")
    private Variables variables;

    private CreateThreadRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.attributes = builder.attributes;
        this.title = builder.title;
        this.variables = builder.variables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateThreadRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return attributes
     */
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return variables
     */
    public Variables getVariables() {
        return this.variables;
    }

    public static final class Builder extends Request.Builder<CreateThreadRequest, Builder> {
        private String name; 
        private java.util.Map<String, String> attributes; 
        private String title; 
        private Variables variables; 

        private Builder() {
            super();
        } 

        private Builder(CreateThreadRequest request) {
            super(request);
            this.name = request.name;
            this.attributes = request.attributes;
            this.title = request.title;
            this.variables = request.variables;
        } 

        /**
         * <p>The name of the DataAgent. It is passed in the request path to specify the DataAgent under which the thread is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>order-analysis-agent</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The custom attributes of the thread. Both keys and values are strings. You can use them to tag the thread or carry business context.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;date&quot;:&quot;2026-08&quot;}</p>
         */
        public Builder attributes(java.util.Map<String, String> attributes) {
            this.putBodyParameter("attributes", attributes);
            this.attributes = attributes;
            return this;
        }

        /**
         * <p>The thread title. You do not need to specify this parameter during creation. The service automatically generates and maintains the thread title based on the conversation content. To customize the title, call UpdateThread after the thread is created.</p>
         * 
         * <strong>example:</strong>
         * <p>Troubleshoot abnormal order volume</p>
         */
        public Builder title(String title) {
            this.putBodyParameter("title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>The context variables of the thread, which are used to restrict the thread to the specified Simple Log Service resources.</p>
         */
        public Builder variables(Variables variables) {
            this.putBodyParameter("variables", variables);
            this.variables = variables;
            return this;
        }

        @Override
        public CreateThreadRequest build() {
            return new CreateThreadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateThreadRequest} extends {@link TeaModel}
     *
     * <p>CreateThreadRequest</p>
     */
    public static class Variables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("project")
        private String project;

        @com.aliyun.core.annotation.NameInMap("workspace")
        private String workspace;

        private Variables(Builder builder) {
            this.project = builder.project;
            this.workspace = builder.workspace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Variables create() {
            return builder().build();
        }

        /**
         * @return project
         */
        public String getProject() {
            return this.project;
        }

        /**
         * @return workspace
         */
        public String getWorkspace() {
            return this.workspace;
        }

        public static final class Builder {
            private String project; 
            private String workspace; 

            private Builder() {
            } 

            private Builder(Variables model) {
                this.project = model.project;
                this.workspace = model.workspace;
            } 

            /**
             * <p>The name of the Simple Log Service project associated with the thread.</p>
             * 
             * <strong>example:</strong>
             * <p>etl-dev</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The name of the workspace associated with the thread.</p>
             * 
             * <strong>example:</strong>
             * <p>order-workspace</p>
             */
            public Builder workspace(String workspace) {
                this.workspace = workspace;
                return this;
            }

            public Variables build() {
                return new Variables(this);
            } 

        } 

    }
}
