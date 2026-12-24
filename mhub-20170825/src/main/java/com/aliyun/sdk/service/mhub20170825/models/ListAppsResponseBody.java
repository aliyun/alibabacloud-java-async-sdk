// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.mhub20170825.models;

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
 * {@link ListAppsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAppsResponseBody</p>
 */
public class ListAppsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppInfos")
    private AppInfos appInfos;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    @com.aliyun.core.annotation.NameInMap("UbsmsStatus")
    private String ubsmsStatus;

    private ListAppsResponseBody(Builder builder) {
        this.appInfos = builder.appInfos;
        this.requestId = builder.requestId;
        this.total = builder.total;
        this.ubsmsStatus = builder.ubsmsStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAppsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appInfos
     */
    public AppInfos getAppInfos() {
        return this.appInfos;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    /**
     * @return ubsmsStatus
     */
    public String getUbsmsStatus() {
        return this.ubsmsStatus;
    }

    public static final class Builder {
        private AppInfos appInfos; 
        private String requestId; 
        private Integer total; 
        private String ubsmsStatus; 

        private Builder() {
        } 

        private Builder(ListAppsResponseBody model) {
            this.appInfos = model.appInfos;
            this.requestId = model.requestId;
            this.total = model.total;
            this.ubsmsStatus = model.ubsmsStatus;
        } 

        /**
         * AppInfos.
         */
        public Builder appInfos(AppInfos appInfos) {
            this.appInfos = appInfos;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>126D4DDD-05A5-49B1-B18C-39C4A929BFB2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of applications.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        /**
         * <p>The current account status. Valid values:</p>
         * <ul>
         * <li>enabled: Activated.</li>
         * <li>disabled: Disabled.</li>
         * <li>inDebt: Suspended for 24 hours or less.</li>
         * <li>inDebt24h: Suspended for more than 24 hours.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>enabled</p>
         */
        public Builder ubsmsStatus(String ubsmsStatus) {
            this.ubsmsStatus = ubsmsStatus;
            return this;
        }

        public ListAppsResponseBody build() {
            return new ListAppsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAppsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAppsResponseBody</p>
     */
    public static class AppInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppKey")
        private String appKey;

        @com.aliyun.core.annotation.NameInMap("AppName")
        private String appName;

        @com.aliyun.core.annotation.NameInMap("BundleId")
        private String bundleId;

        @com.aliyun.core.annotation.NameInMap("DataRegion")
        private String dataRegion;

        @com.aliyun.core.annotation.NameInMap("EncodedIcon")
        private String encodedIcon;

        @com.aliyun.core.annotation.NameInMap("IndustryId")
        private Integer industryId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PackageName")
        private String packageName;

        @com.aliyun.core.annotation.NameInMap("Readonly")
        private Boolean readonly;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private AppInfo(Builder builder) {
            this.appKey = builder.appKey;
            this.appName = builder.appName;
            this.bundleId = builder.bundleId;
            this.dataRegion = builder.dataRegion;
            this.encodedIcon = builder.encodedIcon;
            this.industryId = builder.industryId;
            this.name = builder.name;
            this.packageName = builder.packageName;
            this.readonly = builder.readonly;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AppInfo create() {
            return builder().build();
        }

        /**
         * @return appKey
         */
        public String getAppKey() {
            return this.appKey;
        }

        /**
         * @return appName
         */
        public String getAppName() {
            return this.appName;
        }

        /**
         * @return bundleId
         */
        public String getBundleId() {
            return this.bundleId;
        }

        /**
         * @return dataRegion
         */
        public String getDataRegion() {
            return this.dataRegion;
        }

        /**
         * @return encodedIcon
         */
        public String getEncodedIcon() {
            return this.encodedIcon;
        }

        /**
         * @return industryId
         */
        public Integer getIndustryId() {
            return this.industryId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return packageName
         */
        public String getPackageName() {
            return this.packageName;
        }

        /**
         * @return readonly
         */
        public Boolean getReadonly() {
            return this.readonly;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private String appKey; 
            private String appName; 
            private String bundleId; 
            private String dataRegion; 
            private String encodedIcon; 
            private Integer industryId; 
            private String name; 
            private String packageName; 
            private Boolean readonly; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(AppInfo model) {
                this.appKey = model.appKey;
                this.appName = model.appName;
                this.bundleId = model.bundleId;
                this.dataRegion = model.dataRegion;
                this.encodedIcon = model.encodedIcon;
                this.industryId = model.industryId;
                this.name = model.name;
                this.packageName = model.packageName;
                this.readonly = model.readonly;
                this.type = model.type;
            } 

            /**
             * AppKey.
             */
            public Builder appKey(String appKey) {
                this.appKey = appKey;
                return this;
            }

            /**
             * AppName.
             */
            public Builder appName(String appName) {
                this.appName = appName;
                return this;
            }

            /**
             * BundleId.
             */
            public Builder bundleId(String bundleId) {
                this.bundleId = bundleId;
                return this;
            }

            /**
             * DataRegion.
             */
            public Builder dataRegion(String dataRegion) {
                this.dataRegion = dataRegion;
                return this;
            }

            /**
             * EncodedIcon.
             */
            public Builder encodedIcon(String encodedIcon) {
                this.encodedIcon = encodedIcon;
                return this;
            }

            /**
             * IndustryId.
             */
            public Builder industryId(Integer industryId) {
                this.industryId = industryId;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * PackageName.
             */
            public Builder packageName(String packageName) {
                this.packageName = packageName;
                return this;
            }

            /**
             * Readonly.
             */
            public Builder readonly(Boolean readonly) {
                this.readonly = readonly;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public AppInfo build() {
                return new AppInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAppsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAppsResponseBody</p>
     */
    public static class AppInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppInfo")
        private java.util.List<AppInfo> appInfo;

        private AppInfos(Builder builder) {
            this.appInfo = builder.appInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AppInfos create() {
            return builder().build();
        }

        /**
         * @return appInfo
         */
        public java.util.List<AppInfo> getAppInfo() {
            return this.appInfo;
        }

        public static final class Builder {
            private java.util.List<AppInfo> appInfo; 

            private Builder() {
            } 

            private Builder(AppInfos model) {
                this.appInfo = model.appInfo;
            } 

            /**
             * AppInfo.
             */
            public Builder appInfo(java.util.List<AppInfo> appInfo) {
                this.appInfo = appInfo;
                return this;
            }

            public AppInfos build() {
                return new AppInfos(this);
            } 

        } 

    }
}
