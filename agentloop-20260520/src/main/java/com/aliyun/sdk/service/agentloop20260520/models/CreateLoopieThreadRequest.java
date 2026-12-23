// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link CreateLoopieThreadRequest} extends {@link RequestModel}
 *
 * <p>CreateLoopieThreadRequest</p>
 */
public class CreateLoopieThreadRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agentspace")
    private String agentspace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("attributes")
    private java.util.Map<String, String> attributes;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("variables")
    private Variables variables;

    private CreateLoopieThreadRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.agentspace = builder.agentspace;
        this.attributes = builder.attributes;
        this.title = builder.title;
        this.variables = builder.variables;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateLoopieThreadRequest create() {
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
     * @return agentspace
     */
    public String getAgentspace() {
        return this.agentspace;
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

    public static final class Builder extends Request.Builder<CreateLoopieThreadRequest, Builder> {
        private String name; 
        private String agentspace; 
        private java.util.Map<String, String> attributes; 
        private String title; 
        private Variables variables; 

        private Builder() {
            super();
        } 

        private Builder(CreateLoopieThreadRequest request) {
            super(request);
            this.name = request.name;
            this.agentspace = request.agentspace;
            this.attributes = request.attributes;
            this.title = request.title;
            this.variables = request.variables;
        } 

        /**
         * <p>The business name of the Loopie assistant. Set this parameter to agentloop_bot.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agentloop_bot</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> This parameter does not take effect. Specify the AgentSpace to which the session belongs by using attributes.agentspace.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-space</p>
         */
        public Builder agentspace(String agentspace) {
            this.putBodyParameter("agentspace", agentspace);
            this.agentspace = agentspace;
            return this;
        }

        /**
         * <p>The attributes of the session. For a global assistant session, you must set agentspace to the name of the AgentSpace, entry_type to global_assistant, and business_region to the ID of the region where your business is located.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;agentspace&quot;:&quot;demo-space&quot;,&quot;entry_type&quot;:&quot;global_assistant&quot;,&quot;business_region&quot;:&quot;cn-beijing&quot;}</p>
         */
        public Builder attributes(java.util.Map<String, String> attributes) {
            this.putBodyParameter("attributes", attributes);
            this.attributes = attributes;
            return this;
        }

        /**
         * <p>The title of the session, which helps identify the session in the session list.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyze evaluation results</p>
         */
        public Builder title(String title) {
            this.putBodyParameter("title", title);
            this.title = title;
            return this;
        }

        /**
         * <p>Optional. The workspace and Simple Log Service project associated with the session. You do not need to specify this parameter when you use the global assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workspace&quot;:&quot;demo-workspace&quot;,&quot;project&quot;:&quot;demo-project&quot;}</p>
         */
        public Builder variables(Variables variables) {
            this.putBodyParameter("variables", variables);
            this.variables = variables;
            return this;
        }

        @Override
        public CreateLoopieThreadRequest build() {
            return new CreateLoopieThreadRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateLoopieThreadRequest} extends {@link TeaModel}
     *
     * <p>CreateLoopieThreadRequest</p>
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
             * <p>The name of the Simple Log Service project.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-project</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The name of the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-workspace</p>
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
