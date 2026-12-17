// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20190101.models;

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
 * {@link DescribeMetricUnitListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeMetricUnitListResponseBody</p>
 */
public class DescribeMetricUnitListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Result")
    private java.util.List<Result> result;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeMetricUnitListResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.result = builder.result;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMetricUnitListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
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
     * @return result
     */
    public java.util.List<Result> getResult() {
        return this.result;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private java.util.List<Result> result; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeMetricUnitListResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.result = model.result;
            this.success = model.success;
        } 

        /**
         * <p>The status code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The response message.</p>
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
         * <p>131DD9C8-9A32-4428-AD2E-4E3013B6E3A7</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The returned result.</p>
         */
        public Builder result(java.util.List<Result> result) {
            this.result = result;
            return this;
        }

        /**
         * <p>Indicates whether the operation is successful. Valid values:</p>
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

        public DescribeMetricUnitListResponseBody build() {
            return new DescribeMetricUnitListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeMetricUnitListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMetricUnitListResponseBody</p>
     */
    public static class Description extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DisplayNameCn")
        private String displayNameCn;

        @com.aliyun.core.annotation.NameInMap("En")
        private String en;

        private Description(Builder builder) {
            this.cn = builder.cn;
            this.displayNameCn = builder.displayNameCn;
            this.en = builder.en;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Description create() {
            return builder().build();
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return displayNameCn
         */
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        /**
         * @return en
         */
        public String getEn() {
            return this.en;
        }

        public static final class Builder {
            private String cn; 
            private String displayNameCn; 
            private String en; 

            private Builder() {
            } 

            private Builder(Description model) {
                this.cn = model.cn;
                this.displayNameCn = model.displayNameCn;
                this.en = model.en;
            } 

            /**
             * <p>The Chinese description.</p>
             * 
             * <strong>example:</strong>
             * <p>秒</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The Chinese display name.</p>
             * 
             * <strong>example:</strong>
             * <p>是</p>
             */
            public Builder displayNameCn(String displayNameCn) {
                this.displayNameCn = displayNameCn;
                return this;
            }

            /**
             * <p>The English description.</p>
             * 
             * <strong>example:</strong>
             * <p>second</p>
             */
            public Builder en(String en) {
                this.en = en;
                return this;
            }

            public Description build() {
                return new Description(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeMetricUnitListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeMetricUnitListResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Conversions")
        private java.util.Map<String, ?> conversions;

        @com.aliyun.core.annotation.NameInMap("Description")
        private Description description;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Result(Builder builder) {
            this.conversions = builder.conversions;
            this.description = builder.description;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return conversions
         */
        public java.util.Map<String, ?> getConversions() {
            return this.conversions;
        }

        /**
         * @return description
         */
        public Description getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private java.util.Map<String, ?> conversions; 
            private Description description; 
            private String name; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.conversions = model.conversions;
                this.description = model.description;
                this.name = model.name;
            } 

            /**
             * <p>The conversion relationships supported by the current metric unit. The key is the name of the target unit, and the value is the numerical conversion factor. Divide the value in the current unit by this factor to obtain the value in the target unit.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;s&quot;:1.0,&quot;minute&quot;:60.0}</p>
             */
            public Builder conversions(java.util.Map<String, ?> conversions) {
                this.conversions = conversions;
                return this;
            }

            /**
             * <p>The description.</p>
             */
            public Builder description(Description description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name.</p>
             * 
             * <strong>example:</strong>
             * <p>Name</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
}
