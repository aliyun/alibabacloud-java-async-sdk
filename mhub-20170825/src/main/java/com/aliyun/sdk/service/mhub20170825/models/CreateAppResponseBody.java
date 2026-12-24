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
 * {@link CreateAppResponseBody} extends {@link TeaModel}
 *
 * <p>CreateAppResponseBody</p>
 */
public class CreateAppResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppInfo")
    private AppInfo appInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateAppResponseBody(Builder builder) {
        this.appInfo = builder.appInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateAppResponseBody create() {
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

        private Builder(CreateAppResponseBody model) {
            this.appInfo = model.appInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The basic information of the application.</p>
         */
        public Builder appInfo(AppInfo appInfo) {
            this.appInfo = appInfo;
            return this;
        }

        /**
         * <p>The unique identifier of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>126D4DDD-05A5-49B1-B18C-39C4A929****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateAppResponseBody build() {
            return new CreateAppResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateAppResponseBody} extends {@link TeaModel}
     *
     * <p>CreateAppResponseBody</p>
     */
    public static class AppInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppKey")
        private String appKey;

        @com.aliyun.core.annotation.NameInMap("BundleId")
        private String bundleId;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DataRegion")
        private String dataRegion;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ModifyTime")
        private String modifyTime;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PackageName")
        private String packageName;

        @com.aliyun.core.annotation.NameInMap("ProductId")
        private Integer productId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private AppInfo(Builder builder) {
            this.appKey = builder.appKey;
            this.bundleId = builder.bundleId;
            this.createTime = builder.createTime;
            this.dataRegion = builder.dataRegion;
            this.description = builder.description;
            this.modifyTime = builder.modifyTime;
            this.name = builder.name;
            this.packageName = builder.packageName;
            this.productId = builder.productId;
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
         * @return bundleId
         */
        public String getBundleId() {
            return this.bundleId;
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
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return modifyTime
         */
        public String getModifyTime() {
            return this.modifyTime;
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
         * @return productId
         */
        public Integer getProductId() {
            return this.productId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private String appKey; 
            private String bundleId; 
            private String createTime; 
            private String dataRegion; 
            private String description; 
            private String modifyTime; 
            private String name; 
            private String packageName; 
            private Integer productId; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(AppInfo model) {
                this.appKey = model.appKey;
                this.bundleId = model.bundleId;
                this.createTime = model.createTime;
                this.dataRegion = model.dataRegion;
                this.description = model.description;
                this.modifyTime = model.modifyTime;
                this.name = model.name;
                this.packageName = model.packageName;
                this.productId = model.productId;
                this.type = model.type;
            } 

            /**
             * <p>The AppKey of the application, which uniquely identifies the application in API requests.</p>
             * 
             * <strong>example:</strong>
             * <p>123456</p>
             */
            public Builder appKey(String appKey) {
                this.appKey = appKey;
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
             * <p>The UTC time when the application was created.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-16T06:25:52Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The data region of the application. A value of cn indicates China, and a value of sg indicates Singapore. The data region is fixed after the application is created.</p>
             * 
             * <strong>example:</strong>
             * <p>cn</p>
             */
            public Builder dataRegion(String dataRegion) {
                this.dataRegion = dataRegion;
                return this;
            }

            /**
             * <p>The description of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>Application description</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The UTC time when the application was last modified.</p>
             * 
             * <strong>example:</strong>
             * <p>2020-12-16T06:25:52Z</p>
             */
            public Builder modifyTime(String modifyTime) {
                this.modifyTime = modifyTime;
                return this;
            }

            /**
             * <p>The name of the application.</p>
             * 
             * <strong>example:</strong>
             * <p>My application</p>
             */
            public Builder name(String name) {
                this.name = name;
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
             * <p>123456</p>
             */
            public Builder productId(Integer productId) {
                this.productId = productId;
                return this;
            }

            /**
             * <p>The type of the application. Valid values:
             *     - 1: iOS
             *     - 2: Android
             *     - 8: Mobi web
             *     - 9: Mobi mobile</p>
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
