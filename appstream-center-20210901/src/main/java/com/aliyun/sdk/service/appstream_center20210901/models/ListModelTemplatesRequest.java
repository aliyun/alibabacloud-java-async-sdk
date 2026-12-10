// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link ListModelTemplatesRequest} extends {@link RequestModel}
 *
 * <p>ListModelTemplatesRequest</p>
 */
public class ListModelTemplatesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentPlatform")
    private String agentPlatform;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentPlatformList")
    private java.util.List<String> agentPlatformList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentProvider")
    private String agentProvider;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentProviderList")
    private java.util.List<String> agentProviderList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer bizType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("HasModel")
    private Boolean hasModel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeSystemDefaultGroup")
    private Boolean includeSystemDefaultGroup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Language")
    private String language;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelTemplateIdList")
    private java.util.List<String> modelTemplateIdList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RefScope")
    private String refScope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    private ListModelTemplatesRequest(Builder builder) {
        super(builder);
        this.agentPlatform = builder.agentPlatform;
        this.agentPlatformList = builder.agentPlatformList;
        this.agentProvider = builder.agentProvider;
        this.agentProviderList = builder.agentProviderList;
        this.bizType = builder.bizType;
        this.hasModel = builder.hasModel;
        this.includeSystemDefaultGroup = builder.includeSystemDefaultGroup;
        this.language = builder.language;
        this.modelTemplateIdList = builder.modelTemplateIdList;
        this.name = builder.name;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.refScope = builder.refScope;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListModelTemplatesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentPlatform
     */
    public String getAgentPlatform() {
        return this.agentPlatform;
    }

    /**
     * @return agentPlatformList
     */
    public java.util.List<String> getAgentPlatformList() {
        return this.agentPlatformList;
    }

    /**
     * @return agentProvider
     */
    public String getAgentProvider() {
        return this.agentProvider;
    }

    /**
     * @return agentProviderList
     */
    public java.util.List<String> getAgentProviderList() {
        return this.agentProviderList;
    }

    /**
     * @return bizType
     */
    public Integer getBizType() {
        return this.bizType;
    }

    /**
     * @return hasModel
     */
    public Boolean getHasModel() {
        return this.hasModel;
    }

    /**
     * @return includeSystemDefaultGroup
     */
    public Boolean getIncludeSystemDefaultGroup() {
        return this.includeSystemDefaultGroup;
    }

    /**
     * @return language
     */
    public String getLanguage() {
        return this.language;
    }

    /**
     * @return modelTemplateIdList
     */
    public java.util.List<String> getModelTemplateIdList() {
        return this.modelTemplateIdList;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return refScope
     */
    public String getRefScope() {
        return this.refScope;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder extends Request.Builder<ListModelTemplatesRequest, Builder> {
        private String agentPlatform; 
        private java.util.List<String> agentPlatformList; 
        private String agentProvider; 
        private java.util.List<String> agentProviderList; 
        private Integer bizType; 
        private Boolean hasModel; 
        private Boolean includeSystemDefaultGroup; 
        private String language; 
        private java.util.List<String> modelTemplateIdList; 
        private String name; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String refScope; 
        private String source; 

        private Builder() {
            super();
        } 

        private Builder(ListModelTemplatesRequest request) {
            super(request);
            this.agentPlatform = request.agentPlatform;
            this.agentPlatformList = request.agentPlatformList;
            this.agentProvider = request.agentProvider;
            this.agentProviderList = request.agentProviderList;
            this.bizType = request.bizType;
            this.hasModel = request.hasModel;
            this.includeSystemDefaultGroup = request.includeSystemDefaultGroup;
            this.language = request.language;
            this.modelTemplateIdList = request.modelTemplateIdList;
            this.name = request.name;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.refScope = request.refScope;
            this.source = request.source;
        } 

        /**
         * <p>The agent platform.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE_AGENTIC_COMPUTER</p>
         */
        public Builder agentPlatform(String agentPlatform) {
            this.putQueryParameter("AgentPlatform", agentPlatform);
            this.agentPlatform = agentPlatform;
            return this;
        }

        /**
         * <p>The list of agent platforms. This parameter supports Common. If both AgentPlatform and this list are specified, AgentPlatform takes precedence and this list is ignored. If no platform filter is specified, ENTERPRISE is used by default, and you must explicitly include COMMON to query Common model groups. If you also filter by provider, set the value to Common.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ENTERPRISE&quot;]</p>
         */
        public Builder agentPlatformList(java.util.List<String> agentPlatformList) {
            this.putQueryParameter("AgentPlatformList", agentPlatformList);
            this.agentPlatformList = agentPlatformList;
            return this;
        }

        /**
         * <p>The name of the agent provider.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenClaw</p>
         */
        public Builder agentProvider(String agentProvider) {
            this.putQueryParameter("AgentProvider", agentProvider);
            this.agentProvider = agentProvider;
            return this;
        }

        /**
         * <p>The list of agent providers. This parameter supports Common. If both AgentProvider and this list are specified, AgentProvider takes precedence and this list is ignored. You must explicitly include COMMON in the platform filter when querying Common model groups.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;OpenClaw&quot;]</p>
         */
        public Builder agentProviderList(java.util.List<String> agentProviderList) {
            this.putQueryParameter("AgentProviderList", agentProviderList);
            this.agentProviderList = agentProviderList;
            return this;
        }

        /**
         * <p>The business type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder bizType(Integer bizType) {
            this.putQueryParameter("BizType", bizType);
            this.bizType = bizType;
            return this;
        }

        /**
         * <p>Specifies whether a model is configured in the group.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder hasModel(Boolean hasModel) {
            this.putQueryParameter("HasModel", hasModel);
            this.hasModel = hasModel;
            return this;
        }

        /**
         * <p>Specifies whether to include the system default group when querying User in the Enterprise and Commercial Edition COMMON or Common authorization list. Default value: false. Matched default groups are ranked after all tenant-created groups.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeSystemDefaultGroup(Boolean includeSystemDefaultGroup) {
            this.putQueryParameter("IncludeSystemDefaultGroup", includeSystemDefaultGroup);
            this.includeSystemDefaultGroup = includeSystemDefaultGroup;
            return this;
        }

        /**
         * <p>The display language for the names and descriptions of system default groups. This parameter is also used for name-based searches. Valid values: zh-CN, en-US, ja-JP, and zh-TW. If this parameter is not specified or an unsupported value is provided, Simplified Chinese is used.</p>
         * 
         * <strong>example:</strong>
         * <p>en-US</p>
         */
        public Builder language(String language) {
            this.putQueryParameter("Language", language);
            this.language = language;
            return this;
        }

        /**
         * <p>The list of template group IDs to filter.</p>
         */
        public Builder modelTemplateIdList(java.util.List<String> modelTemplateIdList) {
            String modelTemplateIdListShrink = shrink(modelTemplateIdList, "ModelTemplateIdList", "json");
            this.putQueryParameter("ModelTemplateIdList", modelTemplateIdListShrink);
            this.modelTemplateIdList = modelTemplateIdList;
            return this;
        }

        /**
         * <p>The name of the model group. Fuzzy match is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>coding-openai</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Specifying 0 or 1 returns the same result.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The authorization scope filter. Valid values: ALL_USER, USER_MIXED, and RESOURCE_MIXED in strict uppercase. Case variants and unknown values return an InvalidParameter error. If this parameter is not specified, no filtering is applied. Unlike the create and update operations, RESOURCE_MIXED is allowed in filter scenarios to filter non-Common model groups.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL_USER</p>
         */
        public Builder refScope(String refScope) {
            this.putQueryParameter("RefScope", refScope);
            this.refScope = refScope;
            return this;
        }

        /**
         * <p>The template source filter. Valid values: User for tenant-created templates (default if not specified) and System for system-preset templates.</p>
         * 
         * <strong>example:</strong>
         * <p>User</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        @Override
        public ListModelTemplatesRequest build() {
            return new ListModelTemplatesRequest(this);
        } 

    } 

}
