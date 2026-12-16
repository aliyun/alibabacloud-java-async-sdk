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
 * {@link DescribeAttestorResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeAttestorResponseBody</p>
 */
public class DescribeAttestorResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Attestor")
    private Attestor attestor;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeAttestorResponseBody(Builder builder) {
        this.attestor = builder.attestor;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeAttestorResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return attestor
     */
    public Attestor getAttestor() {
        return this.attestor;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Attestor attestor; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeAttestorResponseBody model) {
            this.attestor = model.attestor;
            this.requestId = model.requestId;
        } 

        /**
         * Attestor.
         */
        public Builder attestor(Attestor attestor) {
            this.attestor = attestor;
            return this;
        }

        /**
         * RequestId.
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeAttestorResponseBody build() {
            return new DescribeAttestorResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeAttestorResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeAttestorResponseBody</p>
     */
    public static class Attestor extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("KeyId")
        private String keyId;

        @com.aliyun.core.annotation.NameInMap("KeyRegionId")
        private String keyRegionId;

        @com.aliyun.core.annotation.NameInMap("KeyVersionId")
        private String keyVersionId;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Remark")
        private String remark;

        private Attestor(Builder builder) {
            this.keyId = builder.keyId;
            this.keyRegionId = builder.keyRegionId;
            this.keyVersionId = builder.keyVersionId;
            this.name = builder.name;
            this.remark = builder.remark;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Attestor create() {
            return builder().build();
        }

        /**
         * @return keyId
         */
        public String getKeyId() {
            return this.keyId;
        }

        /**
         * @return keyRegionId
         */
        public String getKeyRegionId() {
            return this.keyRegionId;
        }

        /**
         * @return keyVersionId
         */
        public String getKeyVersionId() {
            return this.keyVersionId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return remark
         */
        public String getRemark() {
            return this.remark;
        }

        public static final class Builder {
            private String keyId; 
            private String keyRegionId; 
            private String keyVersionId; 
            private String name; 
            private String remark; 

            private Builder() {
            } 

            private Builder(Attestor model) {
                this.keyId = model.keyId;
                this.keyRegionId = model.keyRegionId;
                this.keyVersionId = model.keyVersionId;
                this.name = model.name;
                this.remark = model.remark;
            } 

            /**
             * KeyId.
             */
            public Builder keyId(String keyId) {
                this.keyId = keyId;
                return this;
            }

            /**
             * KeyRegionId.
             */
            public Builder keyRegionId(String keyRegionId) {
                this.keyRegionId = keyRegionId;
                return this;
            }

            /**
             * KeyVersionId.
             */
            public Builder keyVersionId(String keyVersionId) {
                this.keyVersionId = keyVersionId;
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
             * Remark.
             */
            public Builder remark(String remark) {
                this.remark = remark;
                return this;
            }

            public Attestor build() {
                return new Attestor(this);
            } 

        } 

    }
}
