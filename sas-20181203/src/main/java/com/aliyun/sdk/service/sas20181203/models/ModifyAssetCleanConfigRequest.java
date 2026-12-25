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
 * {@link ModifyAssetCleanConfigRequest} extends {@link RequestModel}
 *
 * <p>ModifyAssetCleanConfigRequest</p>
 */
public class ModifyAssetCleanConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AssetCleanConfigs")
    private java.util.List<AssetCleanConfigs> assetCleanConfigs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    private ModifyAssetCleanConfigRequest(Builder builder) {
        super(builder);
        this.assetCleanConfigs = builder.assetCleanConfigs;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAssetCleanConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return assetCleanConfigs
     */
    public java.util.List<AssetCleanConfigs> getAssetCleanConfigs() {
        return this.assetCleanConfigs;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public static final class Builder extends Request.Builder<ModifyAssetCleanConfigRequest, Builder> {
        private java.util.List<AssetCleanConfigs> assetCleanConfigs; 
        private Long resourceDirectoryAccountId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyAssetCleanConfigRequest request) {
            super(request);
            this.assetCleanConfigs = request.assetCleanConfigs;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
        } 

        /**
         * <p>The list of asset cleanup configurations.</p>
         */
        public Builder assetCleanConfigs(java.util.List<AssetCleanConfigs> assetCleanConfigs) {
            this.putQueryParameter("AssetCleanConfigs", assetCleanConfigs);
            this.assetCleanConfigs = assetCleanConfigs;
            return this;
        }

        /**
         * <p>The ID of the resource folder member accounts (Alibaba Cloud account).</p>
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

        @Override
        public ModifyAssetCleanConfigRequest build() {
            return new ModifyAssetCleanConfigRequest(this);
        } 

    } 

    /**
     * 
     * {@link ModifyAssetCleanConfigRequest} extends {@link TeaModel}
     *
     * <p>ModifyAssetCleanConfigRequest</p>
     */
    public static class AssetCleanConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CleanDays")
        private Integer cleanDays;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private AssetCleanConfigs(Builder builder) {
            this.cleanDays = builder.cleanDays;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssetCleanConfigs create() {
            return builder().build();
        }

        /**
         * @return cleanDays
         */
        public Integer getCleanDays() {
            return this.cleanDays;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private Integer cleanDays; 
            private Integer status; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(AssetCleanConfigs model) {
                this.cleanDays = model.cleanDays;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The number of offline days after which servers outside Alibaba Cloud are automatically cleaned up. Valid values: integers from 1 to 30.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder cleanDays(Integer cleanDays) {
                this.cleanDays = cleanDays;
                return this;
            }

            /**
             * <p>Specifies whether to enable automatic cleanup of offline servers outside Alibaba Cloud. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: no</li>
             * <li><strong>1</strong>: yes</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of server to clean up. Valid values:</p>
             * <p>· <strong>1</strong>: servers outside Alibaba Cloud</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public AssetCleanConfigs build() {
                return new AssetCleanConfigs(this);
            } 

        } 

    }
}
