// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link ListInstanceCatalogRequest} extends {@link RequestModel}
 *
 * <p>ListInstanceCatalogRequest</p>
 */
public class ListInstanceCatalogRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AllType")
    private Boolean allType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OnlyCustom")
    private Boolean onlyCustom;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequirementIds")
    private java.util.List<Long> requirementIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StandardIds")
    private java.util.List<Long> standardIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskSources")
    private java.util.List<String> taskSources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Types")
    private java.util.List<String> types;

    private ListInstanceCatalogRequest(Builder builder) {
        super(builder);
        this.allType = builder.allType;
        this.lang = builder.lang;
        this.onlyCustom = builder.onlyCustom;
        this.regionId = builder.regionId;
        this.requirementIds = builder.requirementIds;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.standardIds = builder.standardIds;
        this.taskSources = builder.taskSources;
        this.types = builder.types;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListInstanceCatalogRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return allType
     */
    public Boolean getAllType() {
        return this.allType;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return onlyCustom
     */
    public Boolean getOnlyCustom() {
        return this.onlyCustom;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return requirementIds
     */
    public java.util.List<Long> getRequirementIds() {
        return this.requirementIds;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return standardIds
     */
    public java.util.List<Long> getStandardIds() {
        return this.standardIds;
    }

    /**
     * @return taskSources
     */
    public java.util.List<String> getTaskSources() {
        return this.taskSources;
    }

    /**
     * @return types
     */
    public java.util.List<String> getTypes() {
        return this.types;
    }

    public static final class Builder extends Request.Builder<ListInstanceCatalogRequest, Builder> {
        private Boolean allType; 
        private String lang; 
        private Boolean onlyCustom; 
        private String regionId; 
        private java.util.List<Long> requirementIds; 
        private Long resourceDirectoryAccountId; 
        private java.util.List<Long> standardIds; 
        private java.util.List<String> taskSources; 
        private java.util.List<String> types; 

        private Builder() {
            super();
        } 

        private Builder(ListInstanceCatalogRequest request) {
            super(request);
            this.allType = request.allType;
            this.lang = request.lang;
            this.onlyCustom = request.onlyCustom;
            this.regionId = request.regionId;
            this.requirementIds = request.requirementIds;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.standardIds = request.standardIds;
            this.taskSources = request.taskSources;
            this.types = request.types;
        } 

        /**
         * <p>Specifies whether to skip filtering the currently effective predefined asset scope. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Skips filtering.</li>
         * <li><strong>false</strong>: Filters the scope. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder allType(Boolean allType) {
            this.putQueryParameter("AllType", allType);
            this.allType = allType;
            return this;
        }

        /**
         * <p>The language of the request and response messages. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>Specifies whether to filter assets that support custom checks. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Filters assets that support custom checks.</li>
         * <li><strong>false</strong>: Includes all checked assets. This is the default value.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder onlyCustom(Boolean onlyCustom) {
            this.putQueryParameter("OnlyCustom", onlyCustom);
            this.onlyCustom = onlyCustom;
            return this;
        }

        /**
         * <p>The region ID of the instance to query. Valid values:</p>
         * <ul>
         * <li><strong>cn-hangzhou</strong>: Center</li>
         * <li><strong>ap-southeast-1</strong>: Singapore</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The IDs of the requirements.</p>
         */
        public Builder requirementIds(java.util.List<Long> requirementIds) {
            this.putQueryParameter("RequirementIds", requirementIds);
            this.requirementIds = requirementIds;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The IDs of the standards.</p>
         */
        public Builder standardIds(java.util.List<Long> standardIds) {
            this.putQueryParameter("StandardIds", standardIds);
            this.standardIds = standardIds;
            return this;
        }

        /**
         * <p>The sources of the tasks.</p>
         */
        public Builder taskSources(java.util.List<String> taskSources) {
            this.putQueryParameter("TaskSources", taskSources);
            this.taskSources = taskSources;
            return this;
        }

        /**
         * <p>The types of the check standards.</p>
         */
        public Builder types(java.util.List<String> types) {
            this.putQueryParameter("Types", types);
            this.types = types;
            return this;
        }

        @Override
        public ListInstanceCatalogRequest build() {
            return new ListInstanceCatalogRequest(this);
        } 

    } 

}
