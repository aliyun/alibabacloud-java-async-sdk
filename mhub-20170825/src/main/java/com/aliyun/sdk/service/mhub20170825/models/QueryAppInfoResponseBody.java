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
 * {@link QueryAppInfoResponseBody} extends {@link TeaModel}
 *
 * <p>QueryAppInfoResponseBody</p>
 */
public class QueryAppInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppInfo")
    private AppInfo appInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryAppInfoResponseBody(Builder builder) {
        this.appInfo = builder.appInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryAppInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appInfo
     */
    public AppInfo getAppInfo() {
        return this.appInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private AppInfo appInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryAppInfoResponseBody model) {
            this.appInfo = model.appInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The basic information about the application.</p>
         */
        public Builder appInfo(AppInfo appInfo) {
            this.appInfo = appInfo;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>126D4DDD-05A5-49B1-B18C-39C4A929BFB2</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public QueryAppInfoResponseBody build() {
            return new QueryAppInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryAppInfoResponseBody} extends {@link TeaModel}
     *
     * <p>QueryAppInfoResponseBody</p>
     */
    public static class AppInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppKey")
        private String appKey;

        @com.aliyun.core.annotation.NameInMap("AppName")
        private String appName;

        @com.aliyun.core.annotation.NameInMap("BundleId")
        private String bundleId;

        @com.aliyun.core.annotation.NameInMap("CertDevelopAvail")
        private Boolean certDevelopAvail;

        @com.aliyun.core.annotation.NameInMap("CertDevelopExpiration")
        private String certDevelopExpiration;

        @com.aliyun.core.annotation.NameInMap("CertProductAvail")
        private Boolean certProductAvail;

        @com.aliyun.core.annotation.NameInMap("CertProductExpiration")
        private String certProductExpiration;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DataRegion")
        private String dataRegion;

        @com.aliyun.core.annotation.NameInMap("EncodedIcon")
        private String encodedIcon;

        @com.aliyun.core.annotation.NameInMap("IndustryId")
        private Integer industryId;

        @com.aliyun.core.annotation.NameInMap("PackageName")
        private String packageName;

        @com.aliyun.core.annotation.NameInMap("ProductId")
        private Long productId;

        @com.aliyun.core.annotation.NameInMap("Readonly")
        private Boolean readonly;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private AppInfo(Builder builder) {
            this.appKey = builder.appKey;
            this.appName = builder.appName;
            this.bundleId = builder.bundleId;
            this.certDevelopAvail = builder.certDevelopAvail;
            this.certDevelopExpiration = builder.certDevelopExpiration;
            this.certProductAvail = builder.certProductAvail;
            this.certProductExpiration = builder.certProductExpiration;
            this.createTime = builder.createTime;
            this.dataRegion = builder.dataRegion;
            this.encodedIcon = builder.encodedIcon;
            this.industryId = builder.industryId;
            this.packageName = builder.packageName;
            this.productId = builder.productId;
            this.readonly = builder.readonly;
            this.status = builder.status;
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
         * @return certDevelopAvail
         */
        public Boolean getCertDevelopAvail() {
            return this.certDevelopAvail;
        }

        /**
         * @return certDevelopExpiration
         */
        public String getCertDevelopExpiration() {
            return this.certDevelopExpiration;
        }

        /**
         * @return certProductAvail
         */
        public Boolean getCertProductAvail() {
            return this.certProductAvail;
        }

        /**
         * @return certProductExpiration
         */
        public String getCertProductExpiration() {
            return this.certProductExpiration;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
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
         * @return packageName
         */
        public String getPackageName() {
            return this.packageName;
        }

        /**
         * @return productId
         */
        public Long getProductId() {
            return this.productId;
        }

        /**
         * @return readonly
         */
        public Boolean getReadonly() {
            return this.readonly;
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
            private String appKey; 
            private String appName; 
            private String bundleId; 
            private Boolean certDevelopAvail; 
            private String certDevelopExpiration; 
            private Boolean certProductAvail; 
            private String certProductExpiration; 
            private String createTime; 
            private String dataRegion; 
            private String encodedIcon; 
            private Integer industryId; 
            private String packageName; 
            private Long productId; 
            private Boolean readonly; 
            private Integer status; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(AppInfo model) {
                this.appKey = model.appKey;
                this.appName = model.appName;
                this.bundleId = model.bundleId;
                this.certDevelopAvail = model.certDevelopAvail;
                this.certDevelopExpiration = model.certDevelopExpiration;
                this.certProductAvail = model.certProductAvail;
                this.certProductExpiration = model.certProductExpiration;
                this.createTime = model.createTime;
                this.dataRegion = model.dataRegion;
                this.encodedIcon = model.encodedIcon;
                this.industryId = model.industryId;
                this.packageName = model.packageName;
                this.productId = model.productId;
                this.readonly = model.readonly;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The AppKey that uniquely identifies the application.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder appKey(String appKey) {
                this.appKey = appKey;
                return this;
            }

            /**
             * <p>The name of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>My application</p>
             */
            public Builder appName(String appName) {
                this.appName = appName;
                return this;
            }

            /**
             * <p>The bundle ID of the iOS application.</p>
             * 
             * <strong>example:</strong>
             * <p>com.test.ios</p>
             */
            public Builder bundleId(String bundleId) {
                this.bundleId = bundleId;
                return this;
            }

            /**
             * <p>Indicates whether the developer push certificate in the push configuration is available.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder certDevelopAvail(Boolean certDevelopAvail) {
                this.certDevelopAvail = certDevelopAvail;
                return this;
            }

            /**
             * <p>The expiration time of the push developer certificate, in UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-16T06:25:52Z</p>
             */
            public Builder certDevelopExpiration(String certDevelopExpiration) {
                this.certDevelopExpiration = certDevelopExpiration;
                return this;
            }

            /**
             * <p>Indicates whether the production push certificate in the push configuration is available.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder certProductAvail(Boolean certProductAvail) {
                this.certProductAvail = certProductAvail;
                return this;
            }

            /**
             * <p>The expiration time of the push production certificate, in UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-16T06:25:52Z</p>
             */
            public Builder certProductExpiration(String certProductExpiration) {
                this.certProductExpiration = certProductExpiration;
                return this;
            }

            /**
             * <p>The time when the application was created, in UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-16T06:25:52Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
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
             * <p>The Base64-encoded string of the icon image.</p>
             * 
             * <strong>example:</strong>
             * <p>Base64-encoded string of the icon image</p>
             */
            public Builder encodedIcon(String encodedIcon) {
                this.encodedIcon = encodedIcon;
                return this;
            }

            /**
             * <p>The industry ID. Valid values:</p>
             * <ul>
             * <li>0: Social.</li>
             * <li>1: Photo and Video.</li>
             * <li>2: Productivity.</li>
             * <li>3: Lifestyle.</li>
             * <li>4: Food and Drink.</li>
             * <li>5: Utilities.</li>
             * <li>6: Entertainment.</li>
             * <li>7: Games.</li>
             * <li>8: Kids.</li>
             * <li>9: Education.</li>
             * <li>10: Newspapers and Magazines.</li>
             * <li>11: Health and Fitness.</li>
             * <li>12: Travel.</li>
             * <li>13: Music.</li>
             * <li>14: Sports.</li>
             * <li>15: Business.</li>
             * <li>16: News.</li>
             * <li>17: Finance.</li>
             * <li>18: Reference.</li>
             * <li>19: Navigation.</li>
             * <li>20: Medical.</li>
             * <li>21: Books.</li>
             * <li>22: Weather.</li>
             * <li>23: Smart IoT.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder industryId(Integer industryId) {
                this.industryId = industryId;
                return this;
            }

            /**
             * <p>The package name of the Android application.</p>
             * 
             * <strong>example:</strong>
             * <p>com.test.android</p>
             */
            public Builder packageName(String packageName) {
                this.packageName = packageName;
                return this;
            }

            /**
             * <p>The ID of the workspace to which the application belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>1234</p>
             */
            public Builder productId(Long productId) {
                this.productId = productId;
                return this;
            }

            /**
             * <p>Indicates whether the application is in a read-only state.</p>
             * <blockquote>
             * <p>This field is used in specific scenarios and can be ignored if not needed.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder readonly(Boolean readonly) {
                this.readonly = readonly;
                return this;
            }

            /**
             * <p>The status of the application. Valid values:</p>
             * <ul>
             * <li>0: Normal.</li>
             * <li>-1: Soft deleted.</li>
             * <li>-2: Permanently deleted.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the application. Valid values:</p>
             * <ul>
             * <li>1: iOS.</li>
             * <li>2: Android.</li>
             * <li>8: Mobi web.</li>
             * <li>9: Mobi mobile.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
}
