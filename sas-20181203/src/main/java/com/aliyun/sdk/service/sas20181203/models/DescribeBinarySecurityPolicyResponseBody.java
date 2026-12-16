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
 * {@link DescribeBinarySecurityPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeBinarySecurityPolicyResponseBody</p>
 */
public class DescribeBinarySecurityPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BinarySecurityPolicy")
    private BinarySecurityPolicy binarySecurityPolicy;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeBinarySecurityPolicyResponseBody(Builder builder) {
        this.binarySecurityPolicy = builder.binarySecurityPolicy;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeBinarySecurityPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return binarySecurityPolicy
     */
    public BinarySecurityPolicy getBinarySecurityPolicy() {
        return this.binarySecurityPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private BinarySecurityPolicy binarySecurityPolicy; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeBinarySecurityPolicyResponseBody model) {
            this.binarySecurityPolicy = model.binarySecurityPolicy;
            this.requestId = model.requestId;
        } 

        /**
         * BinarySecurityPolicy.
         */
        public Builder binarySecurityPolicy(BinarySecurityPolicy binarySecurityPolicy) {
            this.binarySecurityPolicy = binarySecurityPolicy;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeBinarySecurityPolicyResponseBody build() {
            return new DescribeBinarySecurityPolicyResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeBinarySecurityPolicyResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeBinarySecurityPolicyResponseBody</p>
     */
    public static class BinarySecurityPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Namespaces")
        private java.util.List<String> namespaces;

        @com.aliyun.core.annotation.NameInMap("Policy")
        private java.util.Map<String, ?> policy;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private BinarySecurityPolicy(Builder builder) {
            this.name = builder.name;
            this.namespaces = builder.namespaces;
            this.policy = builder.policy;
            this.remark = builder.remark;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BinarySecurityPolicy create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return namespaces
         */
        public java.util.List<String> getNamespaces() {
            return this.namespaces;
        }

        /**
         * @return policy
         */
        public java.util.Map<String, ?> getPolicy() {
            return this.policy;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String name; 
            private java.util.List<String> namespaces; 
            private java.util.Map<String, ?> policy; 
            private String remark; 
            private String status; 

            private Builder() {
            } 

            private Builder(BinarySecurityPolicy model) {
                this.name = model.name;
                this.namespaces = model.namespaces;
                this.policy = model.policy;
                this.remark = model.remark;
                this.status = model.status;
            } 

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * Namespaces.
             */
            public Builder namespaces(java.util.List<String> namespaces) {
                this.namespaces = namespaces;
                return this;
            }

            /**
             * Policy.
             */
            public Builder policy(java.util.Map<String, ?> policy) {
                this.policy = policy;
                return this;
            }

            /**
             * Remark.
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            /**
             * Status.
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public BinarySecurityPolicy build() {
                return new BinarySecurityPolicy(this);
            } 

        } 

    }
}
