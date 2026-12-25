// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sgw20180511.models;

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
 * {@link DescribeGatewayModificationClassesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeGatewayModificationClassesResponseBody</p>
 */
public class DescribeGatewayModificationClassesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TargetGatewayClasses")
    private TargetGatewayClasses targetGatewayClasses;

    private DescribeGatewayModificationClassesResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.targetGatewayClasses = builder.targetGatewayClasses;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeGatewayModificationClassesResponseBody create() {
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
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return targetGatewayClasses
     */
    public TargetGatewayClasses getTargetGatewayClasses() {
        return this.targetGatewayClasses;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private String requestId; 
        private Boolean success; 
        private TargetGatewayClasses targetGatewayClasses; 

        private Builder() {
        } 

        private Builder(DescribeGatewayModificationClassesResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
            this.targetGatewayClasses = model.targetGatewayClasses;
        } 

        /**
         * <p>The status code. A status code of 200 indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The description of the request result.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>FA8951CC-A534-425D-8705-F9A5CF9FD555</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * TargetGatewayClasses.
         */
        public Builder targetGatewayClasses(TargetGatewayClasses targetGatewayClasses) {
            this.targetGatewayClasses = targetGatewayClasses;
            return this;
        }

        public DescribeGatewayModificationClassesResponseBody build() {
            return new DescribeGatewayModificationClassesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeGatewayModificationClassesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayModificationClassesResponseBody</p>
     */
    public static class TargetGatewayClass extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("GatewayClass")
        private String gatewayClass;

        @com.aliyun.core.annotation.NameInMap("IsAvailable")
        private Boolean isAvailable;

        private TargetGatewayClass(Builder builder) {
            this.gatewayClass = builder.gatewayClass;
            this.isAvailable = builder.isAvailable;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetGatewayClass create() {
            return builder().build();
        }

        /**
         * @return gatewayClass
         */
        public String getGatewayClass() {
            return this.gatewayClass;
        }

        /**
         * @return isAvailable
         */
        public Boolean getIsAvailable() {
            return this.isAvailable;
        }

        public static final class Builder {
            private String gatewayClass; 
            private Boolean isAvailable; 

            private Builder() {
            } 

            private Builder(TargetGatewayClass model) {
                this.gatewayClass = model.gatewayClass;
                this.isAvailable = model.isAvailable;
            } 

            /**
             * GatewayClass.
             */
            public Builder gatewayClass(String gatewayClass) {
                this.gatewayClass = gatewayClass;
                return this;
            }

            /**
             * IsAvailable.
             */
            public Builder isAvailable(Boolean isAvailable) {
                this.isAvailable = isAvailable;
                return this;
            }

            public TargetGatewayClass build() {
                return new TargetGatewayClass(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeGatewayModificationClassesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeGatewayModificationClassesResponseBody</p>
     */
    public static class TargetGatewayClasses extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("TargetGatewayClass")
        private java.util.List<TargetGatewayClass> targetGatewayClass;

        private TargetGatewayClasses(Builder builder) {
            this.targetGatewayClass = builder.targetGatewayClass;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetGatewayClasses create() {
            return builder().build();
        }

        /**
         * @return targetGatewayClass
         */
        public java.util.List<TargetGatewayClass> getTargetGatewayClass() {
            return this.targetGatewayClass;
        }

        public static final class Builder {
            private java.util.List<TargetGatewayClass> targetGatewayClass; 

            private Builder() {
            } 

            private Builder(TargetGatewayClasses model) {
                this.targetGatewayClass = model.targetGatewayClass;
            } 

            /**
             * TargetGatewayClass.
             */
            public Builder targetGatewayClass(java.util.List<TargetGatewayClass> targetGatewayClass) {
                this.targetGatewayClass = targetGatewayClass;
                return this;
            }

            public TargetGatewayClasses build() {
                return new TargetGatewayClasses(this);
            } 

        } 

    }
}
