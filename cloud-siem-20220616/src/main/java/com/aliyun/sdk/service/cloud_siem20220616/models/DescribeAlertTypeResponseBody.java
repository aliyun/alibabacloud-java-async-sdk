// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20220616.models;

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
 * {@link DescribeAlertTypeResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAlertTypeResponseBody</p>
 */
public class DescribeAlertTypeResponseBody extends TeaModel {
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

    private DescribeAlertTypeResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAlertTypeResponseBody create() {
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

        private Builder(DescribeAlertTypeResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response data.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9AAA9ED9-78F4-5021-86DC-D51C7511****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request was successful. Valid values:</p>
         * <ul>
         * <li>true: Successful.</li>
         * <li>false: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeAlertTypeResponseBody build() {
            return new DescribeAlertTypeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAlertTypeResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAlertTypeResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AlertType")
        private String alertType;

        @com.aliyun.core.annotation.NameInMap("AlertTypeCategory")
        private String alertTypeCategory;

        @com.aliyun.core.annotation.NameInMap("AlertTypeCategoryMds")
        private String alertTypeCategoryMds;

        @com.aliyun.core.annotation.NameInMap("AlertTypeCategoryOrder")
        private Integer alertTypeCategoryOrder;

        @com.aliyun.core.annotation.NameInMap("AlertTypeMds")
        private String alertTypeMds;

        @com.aliyun.core.annotation.NameInMap("AlertTypeNameEn")
        private String alertTypeNameEn;

        @com.aliyun.core.annotation.NameInMap("AlertTypeNameZh")
        private String alertTypeNameZh;

        private Data(Builder builder) {
            this.alertType = builder.alertType;
            this.alertTypeCategory = builder.alertTypeCategory;
            this.alertTypeCategoryMds = builder.alertTypeCategoryMds;
            this.alertTypeCategoryOrder = builder.alertTypeCategoryOrder;
            this.alertTypeMds = builder.alertTypeMds;
            this.alertTypeNameEn = builder.alertTypeNameEn;
            this.alertTypeNameZh = builder.alertTypeNameZh;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alertType
         */
        public String getAlertType() {
            return this.alertType;
        }

        /**
         * @return alertTypeCategory
         */
        public String getAlertTypeCategory() {
            return this.alertTypeCategory;
        }

        /**
         * @return alertTypeCategoryMds
         */
        public String getAlertTypeCategoryMds() {
            return this.alertTypeCategoryMds;
        }

        /**
         * @return alertTypeCategoryOrder
         */
        public Integer getAlertTypeCategoryOrder() {
            return this.alertTypeCategoryOrder;
        }

        /**
         * @return alertTypeMds
         */
        public String getAlertTypeMds() {
            return this.alertTypeMds;
        }

        /**
         * @return alertTypeNameEn
         */
        public String getAlertTypeNameEn() {
            return this.alertTypeNameEn;
        }

        /**
         * @return alertTypeNameZh
         */
        public String getAlertTypeNameZh() {
            return this.alertTypeNameZh;
        }

        public static final class Builder {
            private String alertType; 
            private String alertTypeCategory; 
            private String alertTypeCategoryMds; 
            private Integer alertTypeCategoryOrder; 
            private String alertTypeMds; 
            private String alertTypeNameEn; 
            private String alertTypeNameZh; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alertType = model.alertType;
                this.alertTypeCategory = model.alertTypeCategory;
                this.alertTypeCategoryMds = model.alertTypeCategoryMds;
                this.alertTypeCategoryOrder = model.alertTypeCategoryOrder;
                this.alertTypeMds = model.alertTypeMds;
                this.alertTypeNameEn = model.alertTypeNameEn;
                this.alertTypeNameZh = model.alertTypeNameZh;
            } 

            /**
             * <p>The threat type.</p>
             * 
             * <strong>example:</strong>
             * <p>WEBSHELL</p>
             */
            public Builder alertType(String alertType) {
                this.alertType = alertType;
                return this;
            }

            /**
             * <p>The threat type category identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>identity_access</p>
             */
            public Builder alertTypeCategory(String alertTypeCategory) {
                this.alertTypeCategory = alertTypeCategory;
                return this;
            }

            /**
             * <p>The name of the threat type category in the requested language. This parameter is empty if the translation is missing.</p>
             * 
             * <strong>example:</strong>
             * <p>Identity and access</p>
             */
            public Builder alertTypeCategoryMds(String alertTypeCategoryMds) {
                this.alertTypeCategoryMds = alertTypeCategoryMds;
                return this;
            }

            /**
             * <p>The display order of the threat type category.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder alertTypeCategoryOrder(Integer alertTypeCategoryOrder) {
                this.alertTypeCategoryOrder = alertTypeCategoryOrder;
                return this;
            }

            /**
             * <p>The Medusa code of the threat type.</p>
             * 
             * <strong>example:</strong>
             * <p>siem_rule_type_process_abnormal_command</p>
             */
            public Builder alertTypeMds(String alertTypeMds) {
                this.alertTypeMds = alertTypeMds;
                return this;
            }

            /**
             * <p>The English name of the threat type. This parameter is empty if the translation is missing.</p>
             * 
             * <strong>example:</strong>
             * <p>Unusual Logon</p>
             */
            public Builder alertTypeNameEn(String alertTypeNameEn) {
                this.alertTypeNameEn = alertTypeNameEn;
                return this;
            }

            /**
             * <p>The Chinese name of the threat type. This parameter is empty if the translation is missing.</p>
             * 
             * <strong>example:</strong>
             * <p>Unusual logon</p>
             */
            public Builder alertTypeNameZh(String alertTypeNameZh) {
                this.alertTypeNameZh = alertTypeNameZh;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
