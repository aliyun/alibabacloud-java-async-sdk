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
 * {@link ListAssetRefreshTaskConfigRequest} extends {@link RequestModel}
 *
 * <p>ListAssetRefreshTaskConfigRequest</p>
 */
public class ListAssetRefreshTaskConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RefreshConfigType")
    private Integer refreshConfigType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetId")
    private Long targetId;

    private ListAssetRefreshTaskConfigRequest(Builder builder) {
        super(builder);
        this.refreshConfigType = builder.refreshConfigType;
        this.regionId = builder.regionId;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.targetId = builder.targetId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAssetRefreshTaskConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return refreshConfigType
     */
    public Integer getRefreshConfigType() {
        return this.refreshConfigType;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return targetId
     */
    public Long getTargetId() {
        return this.targetId;
    }

    public static final class Builder extends Request.Builder<ListAssetRefreshTaskConfigRequest, Builder> {
        private Integer refreshConfigType; 
        private String regionId; 
        private Long resourceDirectoryAccountId; 
        private Long targetId; 

        private Builder() {
            super();
        } 

        private Builder(ListAssetRefreshTaskConfigRequest request) {
            super(request);
            this.refreshConfigType = request.refreshConfigType;
            this.regionId = request.regionId;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.targetId = request.targetId;
        } 

        /**
         * <p>The configuration type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: host refresh task</li>
         * <li><strong>1</strong>: cloud service refresh task</li>
         * <li><strong>2</strong>: AccessKey scheduled verification task</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder refreshConfigType(Integer refreshConfigType) {
            this.putQueryParameter("RefreshConfigType", refreshConfigType);
            this.refreshConfigType = refreshConfigType;
            return this;
        }

        /**
         * <p>The region of the Security Center instance.</p>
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
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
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
         * <p>The ID of the specified AccessKey record when querying the AccessKey scheduled verification task.</p>
         * 
         * <strong>example:</strong>
         * <p>2295</p>
         */
        public Builder targetId(Long targetId) {
            this.putQueryParameter("TargetId", targetId);
            this.targetId = targetId;
            return this;
        }

        @Override
        public ListAssetRefreshTaskConfigRequest build() {
            return new ListAssetRefreshTaskConfigRequest(this);
        } 

    } 

}
