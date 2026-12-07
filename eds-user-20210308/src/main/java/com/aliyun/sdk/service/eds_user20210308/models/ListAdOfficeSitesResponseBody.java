// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link ListAdOfficeSitesResponseBody} extends {@link TeaModel}
 *
 * <p>ListAdOfficeSitesResponseBody</p>
 */
public class ListAdOfficeSitesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AdOfficeSites")
    private java.util.List<AdOfficeSites> adOfficeSites;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ListAdOfficeSitesResponseBody(Builder builder) {
        this.adOfficeSites = builder.adOfficeSites;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAdOfficeSitesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return adOfficeSites
     */
    public java.util.List<AdOfficeSites> getAdOfficeSites() {
        return this.adOfficeSites;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<AdOfficeSites> adOfficeSites; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListAdOfficeSitesResponseBody model) {
            this.adOfficeSites = model.adOfficeSites;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of AD workspaces for the tenant.</p>
         */
        public Builder adOfficeSites(java.util.List<AdOfficeSites> adOfficeSites) {
            this.adOfficeSites = adOfficeSites;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListAdOfficeSitesResponseBody build() {
            return new ListAdOfficeSitesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAdOfficeSitesResponseBody} extends {@link TeaModel}
     *
     * <p>ListAdOfficeSitesResponseBody</p>
     */
    public static class AdOfficeSites extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AdDomain")
        private String adDomain;

        @com.aliyun.core.annotation.NameInMap("AdName")
        private String adName;

        @com.aliyun.core.annotation.NameInMap("AdRegionId")
        private String adRegionId;

        @com.aliyun.core.annotation.NameInMap("IsSupportAdvancedFeatures")
        private Boolean isSupportAdvancedFeatures;

        @com.aliyun.core.annotation.NameInMap("WorkspaceName")
        private String workspaceName;

        private AdOfficeSites(Builder builder) {
            this.adDomain = builder.adDomain;
            this.adName = builder.adName;
            this.adRegionId = builder.adRegionId;
            this.isSupportAdvancedFeatures = builder.isSupportAdvancedFeatures;
            this.workspaceName = builder.workspaceName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AdOfficeSites create() {
            return builder().build();
        }

        /**
         * @return adDomain
         */
        public String getAdDomain() {
            return this.adDomain;
        }

        /**
         * @return adName
         */
        public String getAdName() {
            return this.adName;
        }

        /**
         * @return adRegionId
         */
        public String getAdRegionId() {
            return this.adRegionId;
        }

        /**
         * @return isSupportAdvancedFeatures
         */
        public Boolean getIsSupportAdvancedFeatures() {
            return this.isSupportAdvancedFeatures;
        }

        /**
         * @return workspaceName
         */
        public String getWorkspaceName() {
            return this.workspaceName;
        }

        public static final class Builder {
            private String adDomain; 
            private String adName; 
            private String adRegionId; 
            private Boolean isSupportAdvancedFeatures; 
            private String workspaceName; 

            private Builder() {
            } 

            private Builder(AdOfficeSites model) {
                this.adDomain = model.adDomain;
                this.adName = model.adName;
                this.adRegionId = model.adRegionId;
                this.isSupportAdvancedFeatures = model.isSupportAdvancedFeatures;
                this.workspaceName = model.workspaceName;
            } 

            /**
             * <p>The enterprise AD domain name associated with the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>ad.example.com</p>
             */
            public Builder adDomain(String adDomain) {
                this.adDomain = adDomain;
                return this;
            }

            /**
             * <p>The name of the AD workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>R&amp;D department workspace</p>
             */
            public Builder adName(String adName) {
                this.adName = adName;
                return this;
            }

            /**
             * <p>The region ID of the AD workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder adRegionId(String adRegionId) {
                this.adRegionId = adRegionId;
                return this;
            }

            /**
             * <p>Indicates whether the AD workspace supports advanced features.</p>
             */
            public Builder isSupportAdvancedFeatures(Boolean isSupportAdvancedFeatures) {
                this.isSupportAdvancedFeatures = isSupportAdvancedFeatures;
                return this;
            }

            /**
             * <p>The ID of the AD workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou+dir-363353****</p>
             */
            public Builder workspaceName(String workspaceName) {
                this.workspaceName = workspaceName;
                return this;
            }

            public AdOfficeSites build() {
                return new AdOfficeSites(this);
            } 

        } 

    }
}
