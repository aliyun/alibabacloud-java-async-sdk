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
 * {@link GetAgentSpaceResponseBody} extends {@link TeaModel}
 *
 * <p>GetAgentSpaceResponseBody</p>
 */
public class GetAgentSpaceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.NameInMap("cmsWorkspace")
    private String cmsWorkspace;

    @com.aliyun.core.annotation.NameInMap("cmsWorkspaceBindType")
    private String cmsWorkspaceBindType;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("mseNamespace")
    private MseNamespace mseNamespace;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("slsProject")
    private String slsProject;

    @com.aliyun.core.annotation.NameInMap("tags")
    private java.util.List<Tags> tags;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    private GetAgentSpaceResponseBody(Builder builder) {
        this.agentSpace = builder.agentSpace;
        this.cmsWorkspace = builder.cmsWorkspace;
        this.cmsWorkspaceBindType = builder.cmsWorkspaceBindType;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.mseNamespace = builder.mseNamespace;
        this.regionId = builder.regionId;
        this.requestId = builder.requestId;
        this.resourceGroupId = builder.resourceGroupId;
        this.slsProject = builder.slsProject;
        this.tags = builder.tags;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAgentSpaceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return cmsWorkspace
     */
    public String getCmsWorkspace() {
        return this.cmsWorkspace;
    }

    /**
     * @return cmsWorkspaceBindType
     */
    public String getCmsWorkspaceBindType() {
        return this.cmsWorkspaceBindType;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return mseNamespace
     */
    public MseNamespace getMseNamespace() {
        return this.mseNamespace;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return slsProject
     */
    public String getSlsProject() {
        return this.slsProject;
    }

    /**
     * @return tags
     */
    public java.util.List<Tags> getTags() {
        return this.tags;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String agentSpace; 
        private String cmsWorkspace; 
        private String cmsWorkspaceBindType; 
        private String createTime; 
        private String description; 
        private MseNamespace mseNamespace; 
        private String regionId; 
        private String requestId; 
        private String resourceGroupId; 
        private String slsProject; 
        private java.util.List<Tags> tags; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(GetAgentSpaceResponseBody model) {
            this.agentSpace = model.agentSpace;
            this.cmsWorkspace = model.cmsWorkspace;
            this.cmsWorkspaceBindType = model.cmsWorkspaceBindType;
            this.createTime = model.createTime;
            this.description = model.description;
            this.mseNamespace = model.mseNamespace;
            this.regionId = model.regionId;
            this.requestId = model.requestId;
            this.resourceGroupId = model.resourceGroupId;
            this.slsProject = model.slsProject;
            this.tags = model.tags;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The name of the AgentSpace.</p>
         * 
         * <strong>example:</strong>
         * <p>test-agent-space</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The CMS workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>test-cms-workspace</p>
         */
        public Builder cmsWorkspace(String cmsWorkspace) {
            this.cmsWorkspace = cmsWorkspace;
            return this;
        }

        /**
         * <p>The binding type of the CloudMonitor 2.0 workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>AutoCreated</p>
         */
        public Builder cmsWorkspaceBindType(String cmsWorkspaceBindType) {
            this.cmsWorkspaceBindType = cmsWorkspaceBindType;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2026-05-05T12:39:36Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The MSE namespace.</p>
         */
        public Builder mseNamespace(MseNamespace mseNamespace) {
            this.mseNamespace = mseNamespace;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>D0173835-9E0F-508F-8BFA-9F556E59C302</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzmhzoaad5oq</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The name of the Simple Log Service project.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1837787111545040-cn-beijing</p>
         */
        public Builder slsProject(String slsProject) {
            this.slsProject = slsProject;
            return this;
        }

        /**
         * <p>The complete standard tags of the active AgentSpace in the current region. An empty array is returned if it is confirmed that no tags exist. This field is omitted if the AgentSpace is not active or the tags cannot be determined. The omission of this field does not indicate that no tags exist.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;test&quot;}]</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * <p>The update time.</p>
         * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
         * 
         * <strong>example:</strong>
         * <p>2025-10-20T02:28:14Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public GetAgentSpaceResponseBody build() {
            return new GetAgentSpaceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetAgentSpaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentSpaceResponseBody</p>
     */
    public static class MseNamespace extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bindType")
        private String bindType;

        @com.aliyun.core.annotation.NameInMap("namespaceId")
        private String namespaceId;

        @com.aliyun.core.annotation.NameInMap("namespaceName")
        private String namespaceName;

        private MseNamespace(Builder builder) {
            this.bindType = builder.bindType;
            this.namespaceId = builder.namespaceId;
            this.namespaceName = builder.namespaceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MseNamespace create() {
            return builder().build();
        }

        /**
         * @return bindType
         */
        public String getBindType() {
            return this.bindType;
        }

        /**
         * @return namespaceId
         */
        public String getNamespaceId() {
            return this.namespaceId;
        }

        /**
         * @return namespaceName
         */
        public String getNamespaceName() {
            return this.namespaceName;
        }

        public static final class Builder {
            private String bindType; 
            private String namespaceId; 
            private String namespaceName; 

            private Builder() {
            } 

            private Builder(MseNamespace model) {
                this.bindType = model.bindType;
                this.namespaceId = model.namespaceId;
                this.namespaceName = model.namespaceName;
            } 

            /**
             * <p>The attach type of the MSE namespace. AutoCreated indicates automatic creation by AgentLoop. UserSelected indicates that an existing namespace is selected and attached when the AgentSpace is created.</p>
             * 
             * <strong>example:</strong>
             * <p>AutoCreated</p>
             */
            public Builder bindType(String bindType) {
                this.bindType = bindType;
                return this;
            }

            /**
             * <p>The ID of the MSE namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>emr-dataware</p>
             */
            public Builder namespaceId(String namespaceId) {
                this.namespaceId = namespaceId;
                return this;
            }

            /**
             * <p>The name of the MSE namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>terraform-alicloud-modules</p>
             */
            public Builder namespaceName(String namespaceName) {
                this.namespaceName = namespaceName;
                return this;
            }

            public MseNamespace build() {
                return new MseNamespace(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetAgentSpaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetAgentSpaceResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>env</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value, which can be an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
}
