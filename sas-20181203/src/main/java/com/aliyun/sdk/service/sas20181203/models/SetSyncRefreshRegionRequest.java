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
 * {@link SetSyncRefreshRegionRequest} extends {@link RequestModel}
 *
 * <p>SetSyncRefreshRegionRequest</p>
 */
public class SetSyncRefreshRegionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DefaultRegion")
    private Integer defaultRegion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionIds")
    private java.util.List<String> regionIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Vendor")
    private String vendor;

    private SetSyncRefreshRegionRequest(Builder builder) {
        super(builder);
        this.defaultRegion = builder.defaultRegion;
        this.regionIds = builder.regionIds;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.vendor = builder.vendor;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetSyncRefreshRegionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defaultRegion
     */
    public Integer getDefaultRegion() {
        return this.defaultRegion;
    }

    /**
     * @return regionIds
     */
    public java.util.List<String> getRegionIds() {
        return this.regionIds;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return vendor
     */
    public String getVendor() {
        return this.vendor;
    }

    public static final class Builder extends Request.Builder<SetSyncRefreshRegionRequest, Builder> {
        private Integer defaultRegion; 
        private java.util.List<String> regionIds; 
        private Long resourceDirectoryAccountId; 
        private String vendor; 

        private Builder() {
            super();
        } 

        private Builder(SetSyncRefreshRegionRequest request) {
            super(request);
            this.defaultRegion = request.defaultRegion;
            this.regionIds = request.regionIds;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.vendor = request.vendor;
        } 

        /**
         * <p>The access type of the multi-cloud site. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: No default site is set. You can select this option.</li>
         * <li><strong>1</strong>: The current site is already the default site.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder defaultRegion(Integer defaultRegion) {
            this.putQueryParameter("DefaultRegion", defaultRegion);
            this.defaultRegion = defaultRegion;
            return this;
        }

        /**
         * <p>The list of regions to synchronize for the current site.</p>
         */
        public Builder regionIds(java.util.List<String> regionIds) {
            this.putQueryParameter("RegionIds", regionIds);
            this.regionIds = regionIds;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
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
         * <p>The cloud asset vendor. Valid values:</p>
         * <ul>
         * <li><strong>Tencent</strong>: Tencent Cloud</li>
         * <li><strong>HUAWEICLOUD</strong>: Huawei Cloud</li>
         * <li><strong>Azure</strong>: Azure</li>
         * <li><strong>AWS</strong>: AWS</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Tencent</p>
         */
        public Builder vendor(String vendor) {
            this.putQueryParameter("Vendor", vendor);
            this.vendor = vendor;
            return this;
        }

        @Override
        public SetSyncRefreshRegionRequest build() {
            return new SetSyncRefreshRegionRequest(this);
        } 

    } 

}
