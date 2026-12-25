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
 * {@link DescribeExpressSyncsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeExpressSyncsResponseBody</p>
 */
public class DescribeExpressSyncsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("ExpressSyncs")
    private ExpressSyncs expressSyncs;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private DescribeExpressSyncsResponseBody(Builder builder) {
        this.code = builder.code;
        this.expressSyncs = builder.expressSyncs;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeExpressSyncsResponseBody create() {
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
     * @return expressSyncs
     */
    public ExpressSyncs getExpressSyncs() {
        return this.expressSyncs;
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
        private String code; 
        private ExpressSyncs expressSyncs; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DescribeExpressSyncsResponseBody model) {
            this.code = model.code;
            this.expressSyncs = model.expressSyncs;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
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
         * ExpressSyncs.
         */
        public Builder expressSyncs(ExpressSyncs expressSyncs) {
            this.expressSyncs = expressSyncs;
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
         * <p>50DE1383-D4A1-433C-98A6-459C1830A888</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The request result. Valid values:</p>
         * <ul>
         * <li>true: Yes.</li>
         * <li>false: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DescribeExpressSyncsResponseBody build() {
            return new DescribeExpressSyncsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeExpressSyncsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeExpressSyncsResponseBody</p>
     */
    public static class ExpressSync extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("BucketPrefix")
        private String bucketPrefix;

        @com.aliyun.core.annotation.NameInMap("BucketRegion")
        private String bucketRegion;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ExpressSyncId")
        private String expressSyncId;

        @com.aliyun.core.annotation.NameInMap("MnsTopic")
        private String mnsTopic;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private ExpressSync(Builder builder) {
            this.bucketName = builder.bucketName;
            this.bucketPrefix = builder.bucketPrefix;
            this.bucketRegion = builder.bucketRegion;
            this.description = builder.description;
            this.expressSyncId = builder.expressSyncId;
            this.mnsTopic = builder.mnsTopic;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExpressSync create() {
            return builder().build();
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
        }

        /**
         * @return bucketPrefix
         */
        public String getBucketPrefix() {
            return this.bucketPrefix;
        }

        /**
         * @return bucketRegion
         */
        public String getBucketRegion() {
            return this.bucketRegion;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return expressSyncId
         */
        public String getExpressSyncId() {
            return this.expressSyncId;
        }

        /**
         * @return mnsTopic
         */
        public String getMnsTopic() {
            return this.mnsTopic;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String bucketName; 
            private String bucketPrefix; 
            private String bucketRegion; 
            private String description; 
            private String expressSyncId; 
            private String mnsTopic; 
            private String name; 

            private Builder() {
            } 

            private Builder(ExpressSync model) {
                this.bucketName = model.bucketName;
                this.bucketPrefix = model.bucketPrefix;
                this.bucketRegion = model.bucketRegion;
                this.description = model.description;
                this.expressSyncId = model.expressSyncId;
                this.mnsTopic = model.mnsTopic;
                this.name = model.name;
            } 

            /**
             * BucketName.
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * BucketPrefix.
             */
            public Builder bucketPrefix(String bucketPrefix) {
                this.bucketPrefix = bucketPrefix;
                return this;
            }

            /**
             * BucketRegion.
             */
            public Builder bucketRegion(String bucketRegion) {
                this.bucketRegion = bucketRegion;
                return this;
            }

            /**
             * Description.
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * ExpressSyncId.
             */
            public Builder expressSyncId(String expressSyncId) {
                this.expressSyncId = expressSyncId;
                return this;
            }

            /**
             * MnsTopic.
             */
            public Builder mnsTopic(String mnsTopic) {
                this.mnsTopic = mnsTopic;
                return this;
            }

            /**
             * Name.
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public ExpressSync build() {
                return new ExpressSync(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeExpressSyncsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeExpressSyncsResponseBody</p>
     */
    public static class ExpressSyncs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExpressSync")
        private java.util.List<ExpressSync> expressSync;

        private ExpressSyncs(Builder builder) {
            this.expressSync = builder.expressSync;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExpressSyncs create() {
            return builder().build();
        }

        /**
         * @return expressSync
         */
        public java.util.List<ExpressSync> getExpressSync() {
            return this.expressSync;
        }

        public static final class Builder {
            private java.util.List<ExpressSync> expressSync; 

            private Builder() {
            } 

            private Builder(ExpressSyncs model) {
                this.expressSync = model.expressSync;
            } 

            /**
             * ExpressSync.
             */
            public Builder expressSync(java.util.List<ExpressSync> expressSync) {
                this.expressSync = expressSync;
                return this;
            }

            public ExpressSyncs build() {
                return new ExpressSyncs(this);
            } 

        } 

    }
}
