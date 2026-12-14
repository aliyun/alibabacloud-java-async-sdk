// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.workorder20210510.models;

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
 * {@link ListProductsResponseBody} extends {@link TeaModel}
 *
 * <p>ListProductsResponseBody</p>
 */
public class ListProductsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListProductsResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListProductsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Integer code; 
        private java.util.List<Data> data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListProductsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * Code.
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * Data.
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * Message.
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * Success.
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public ListProductsResponseBody build() {
            return new ListProductsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListProductsResponseBody} extends {@link TeaModel}
     *
     * <p>ListProductsResponseBody</p>
     */
    public static class Roots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CategoryId")
        private Long categoryId;

        @com.aliyun.core.annotation.NameInMap("CategoryName")
        private String categoryName;

        private Roots(Builder builder) {
            this.categoryId = builder.categoryId;
            this.categoryName = builder.categoryName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Roots create() {
            return builder().build();
        }

        /**
         * @return categoryId
         */
        public Long getCategoryId() {
            return this.categoryId;
        }

        /**
         * @return categoryName
         */
        public String getCategoryName() {
            return this.categoryName;
        }

        public static final class Builder {
            private Long categoryId; 
            private String categoryName; 

            private Builder() {
            } 

            private Builder(Roots model) {
                this.categoryId = model.categoryId;
                this.categoryName = model.categoryName;
            } 

            /**
             * CategoryId.
             */
            public Builder categoryId(Long categoryId) {
                this.categoryId = categoryId;
                return this;
            }

            /**
             * CategoryName.
             */
            public Builder categoryName(String categoryName) {
                this.categoryName = categoryName;
                return this;
            }

            public Roots build() {
                return new Roots(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListProductsResponseBody} extends {@link TeaModel}
     *
     * <p>ListProductsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OrderNumber")
        private Integer orderNumber;

        @com.aliyun.core.annotation.NameInMap("Roots")
        private java.util.List<Roots> roots;

        @com.aliyun.core.annotation.NameInMap("TopCategoryId")
        private Long topCategoryId;

        @com.aliyun.core.annotation.NameInMap("TopCategoryName")
        private String topCategoryName;

        private Data(Builder builder) {
            this.orderNumber = builder.orderNumber;
            this.roots = builder.roots;
            this.topCategoryId = builder.topCategoryId;
            this.topCategoryName = builder.topCategoryName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return orderNumber
         */
        public Integer getOrderNumber() {
            return this.orderNumber;
        }

        /**
         * @return roots
         */
        public java.util.List<Roots> getRoots() {
            return this.roots;
        }

        /**
         * @return topCategoryId
         */
        public Long getTopCategoryId() {
            return this.topCategoryId;
        }

        /**
         * @return topCategoryName
         */
        public String getTopCategoryName() {
            return this.topCategoryName;
        }

        public static final class Builder {
            private Integer orderNumber; 
            private java.util.List<Roots> roots; 
            private Long topCategoryId; 
            private String topCategoryName; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.orderNumber = model.orderNumber;
                this.roots = model.roots;
                this.topCategoryId = model.topCategoryId;
                this.topCategoryName = model.topCategoryName;
            } 

            /**
             * OrderNumber.
             */
            public Builder orderNumber(Integer orderNumber) {
                this.orderNumber = orderNumber;
                return this;
            }

            /**
             * Roots.
             */
            public Builder roots(java.util.List<Roots> roots) {
                this.roots = roots;
                return this;
            }

            /**
             * TopCategoryId.
             */
            public Builder topCategoryId(Long topCategoryId) {
                this.topCategoryId = topCategoryId;
                return this;
            }

            /**
             * TopCategoryName.
             */
            public Builder topCategoryName(String topCategoryName) {
                this.topCategoryName = topCategoryName;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
