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
 * {@link QueryProductInfoResponseBody} extends {@link TeaModel}
 *
 * <p>QueryProductInfoResponseBody</p>
 */
public class QueryProductInfoResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ProductInfo")
    private ProductInfo productInfo;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private QueryProductInfoResponseBody(Builder builder) {
        this.productInfo = builder.productInfo;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryProductInfoResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return productInfo
     */
    public ProductInfo getProductInfo() {
        return this.productInfo;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private ProductInfo productInfo; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(QueryProductInfoResponseBody model) {
            this.productInfo = model.productInfo;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The details of the project.</p>
         */
        public Builder productInfo(ProductInfo productInfo) {
            this.productInfo = productInfo;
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

        public QueryProductInfoResponseBody build() {
            return new QueryProductInfoResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryProductInfoResponseBody} extends {@link TeaModel}
     *
     * <p>QueryProductInfoResponseBody</p>
     */
    public static class ProductInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EncodedIcon")
        private String encodedIcon;

        @com.aliyun.core.annotation.NameInMap("IconName")
        private String iconName;

        @com.aliyun.core.annotation.NameInMap("IndustryId")
        private Integer industryId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Platforms")
        private String platforms;

        @com.aliyun.core.annotation.NameInMap("ProductId")
        private Integer productId;

        @com.aliyun.core.annotation.NameInMap("Readonly")
        private Boolean readonly;

        private ProductInfo(Builder builder) {
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.encodedIcon = builder.encodedIcon;
            this.iconName = builder.iconName;
            this.industryId = builder.industryId;
            this.name = builder.name;
            this.platforms = builder.platforms;
            this.productId = builder.productId;
            this.readonly = builder.readonly;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ProductInfo create() {
            return builder().build();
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
         * @return encodedIcon
         */
        public String getEncodedIcon() {
            return this.encodedIcon;
        }

        /**
         * @return iconName
         */
        public String getIconName() {
            return this.iconName;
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
         * @return platforms
         */
        public String getPlatforms() {
            return this.platforms;
        }

        /**
         * @return productId
         */
        public Integer getProductId() {
            return this.productId;
        }

        /**
         * @return readonly
         */
        public Boolean getReadonly() {
            return this.readonly;
        }

        public static final class Builder {
            private String createTime; 
            private String description; 
            private String encodedIcon; 
            private String iconName; 
            private Integer industryId; 
            private String name; 
            private String platforms; 
            private Integer productId; 
            private Boolean readonly; 

            private Builder() {
            } 

            private Builder(ProductInfo model) {
                this.createTime = model.createTime;
                this.description = model.description;
                this.encodedIcon = model.encodedIcon;
                this.iconName = model.iconName;
                this.industryId = model.industryId;
                this.name = model.name;
                this.platforms = model.platforms;
                this.productId = model.productId;
                this.readonly = model.readonly;
            } 

            /**
             * <p>The time when the application was created, in UTC format.</p>
             * 
             * <strong>example:</strong>
             * <p>2022-12-02T09:50:01Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The brief description of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>endpoint for ecs: kangaroo-xuanji-cn-hangzhou-ecs-console-mirror-0(i-bp1fs84ua5zw4aljdlh1)</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The Base64 string of the icon image.</p>
             * 
             * <strong>example:</strong>
             * <p>Base64 string of the icon image</p>
             */
            public Builder encodedIcon(String encodedIcon) {
                this.encodedIcon = encodedIcon;
                return this;
            }

            /**
             * <p>The name of the icon image.</p>
             * 
             * <strong>example:</strong>
             * <p>Icon name</p>
             */
            public Builder iconName(String iconName) {
                this.iconName = iconName;
                return this;
            }

            /**
             * <p>The industry ID. Valid values:
             *      * 0: Social Networking
             *      * 1: Photo and Video
             *      * 2: Productivity
             *      * 3: Lifestyle
             *      * 4: Food and Drink
             *      * 5: Utilities
             *      * 6: Entertainment
             *      * 7: Games
             *      * 8: Kids
             *      * 9: Education
             *      * 10: Newsstand
             *      * 11: Health and Fitness
             *      * 12: Travel
             *      * 13: Music
             *      * 14: Sports
             *      * 15: Business
             *      * 16: News
             *      * 17: Finance
             *      * 18: Reference
             *      * 19: Navigation
             *      * 20: Medical
             *      * 21: Books
             *      * 22: Weather
             *      * 23: AIoT</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder industryId(Integer industryId) {
                this.industryId = industryId;
                return this;
            }

            /**
             * <p>The name of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>My Project</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The platforms of the applications in the project, including Android and iOS.</p>
             * 
             * <strong>example:</strong>
             * <p>linux/amd64</p>
             */
            public Builder platforms(String platforms) {
                this.platforms = platforms;
                return this;
            }

            /**
             * <p>The ID of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>3910360</p>
             */
            public Builder productId(Integer productId) {
                this.productId = productId;
                return this;
            }

            /**
             * <p>Indicates whether the project is read-only.</p>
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

            public ProductInfo build() {
                return new ProductInfo(this);
            } 

        } 

    }
}
