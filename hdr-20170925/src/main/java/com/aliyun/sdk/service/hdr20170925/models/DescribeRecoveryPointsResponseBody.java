// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DescribeRecoveryPointsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRecoveryPointsResponseBody</p>
 */
public class DescribeRecoveryPointsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RecoveryPoints")
    private RecoveryPoints recoveryPoints;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeRecoveryPointsResponseBody(Builder builder) {
        this.code = builder.code;
        this.message = builder.message;
        this.recoveryPoints = builder.recoveryPoints;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRecoveryPointsResponseBody create() {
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
     * @return recoveryPoints
     */
    public RecoveryPoints getRecoveryPoints() {
        return this.recoveryPoints;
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
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String code; 
        private String message; 
        private RecoveryPoints recoveryPoints; 
        private String requestId; 
        private Boolean success; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeRecoveryPointsResponseBody model) {
            this.code = model.code;
            this.message = model.message;
            this.recoveryPoints = model.recoveryPoints;
            this.requestId = model.requestId;
            this.success = model.success;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * RecoveryPoints.
         */
        public Builder recoveryPoints(RecoveryPoints recoveryPoints) {
            this.recoveryPoints = recoveryPoints;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>8260C928-1A54-545A-A3F2-51E6327D28E6</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>True</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of available recovery points.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeRecoveryPointsResponseBody build() {
            return new DescribeRecoveryPointsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRecoveryPointsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRecoveryPointsResponseBody</p>
     */
    public static class RecoveryPoint extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplicationConsistent")
        private Boolean applicationConsistent;

        @com.aliyun.core.annotation.NameInMap("DisableReason")
        private String disableReason;

        @com.aliyun.core.annotation.NameInMap("Disabled")
        private Boolean disabled;

        @com.aliyun.core.annotation.NameInMap("RecoveryPointId")
        private String recoveryPointId;

        @com.aliyun.core.annotation.NameInMap("RecoveryPointTime")
        private Long recoveryPointTime;

        @com.aliyun.core.annotation.NameInMap("Used")
        private Boolean used;

        private RecoveryPoint(Builder builder) {
            this.applicationConsistent = builder.applicationConsistent;
            this.disableReason = builder.disableReason;
            this.disabled = builder.disabled;
            this.recoveryPointId = builder.recoveryPointId;
            this.recoveryPointTime = builder.recoveryPointTime;
            this.used = builder.used;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecoveryPoint create() {
            return builder().build();
        }

        /**
         * @return applicationConsistent
         */
        public Boolean getApplicationConsistent() {
            return this.applicationConsistent;
        }

        /**
         * @return disableReason
         */
        public String getDisableReason() {
            return this.disableReason;
        }

        /**
         * @return disabled
         */
        public Boolean getDisabled() {
            return this.disabled;
        }

        /**
         * @return recoveryPointId
         */
        public String getRecoveryPointId() {
            return this.recoveryPointId;
        }

        /**
         * @return recoveryPointTime
         */
        public Long getRecoveryPointTime() {
            return this.recoveryPointTime;
        }

        /**
         * @return used
         */
        public Boolean getUsed() {
            return this.used;
        }

        public static final class Builder {
            private Boolean applicationConsistent; 
            private String disableReason; 
            private Boolean disabled; 
            private String recoveryPointId; 
            private Long recoveryPointTime; 
            private Boolean used; 

            private Builder() {
            } 

            private Builder(RecoveryPoint model) {
                this.applicationConsistent = model.applicationConsistent;
                this.disableReason = model.disableReason;
                this.disabled = model.disabled;
                this.recoveryPointId = model.recoveryPointId;
                this.recoveryPointTime = model.recoveryPointTime;
                this.used = model.used;
            } 

            /**
             * ApplicationConsistent.
             */
            public Builder applicationConsistent(Boolean applicationConsistent) {
                this.applicationConsistent = applicationConsistent;
                return this;
            }

            /**
             * DisableReason.
             */
            public Builder disableReason(String disableReason) {
                this.disableReason = disableReason;
                return this;
            }

            /**
             * Disabled.
             */
            public Builder disabled(Boolean disabled) {
                this.disabled = disabled;
                return this;
            }

            /**
             * RecoveryPointId.
             */
            public Builder recoveryPointId(String recoveryPointId) {
                this.recoveryPointId = recoveryPointId;
                return this;
            }

            /**
             * RecoveryPointTime.
             */
            public Builder recoveryPointTime(Long recoveryPointTime) {
                this.recoveryPointTime = recoveryPointTime;
                return this;
            }

            /**
             * Used.
             */
            public Builder used(Boolean used) {
                this.used = used;
                return this;
            }

            public RecoveryPoint build() {
                return new RecoveryPoint(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeRecoveryPointsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRecoveryPointsResponseBody</p>
     */
    public static class RecoveryPoints extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("recoveryPoint")
        private java.util.List<RecoveryPoint> recoveryPoint;

        private RecoveryPoints(Builder builder) {
            this.recoveryPoint = builder.recoveryPoint;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RecoveryPoints create() {
            return builder().build();
        }

        /**
         * @return recoveryPoint
         */
        public java.util.List<RecoveryPoint> getRecoveryPoint() {
            return this.recoveryPoint;
        }

        public static final class Builder {
            private java.util.List<RecoveryPoint> recoveryPoint; 

            private Builder() {
            } 

            private Builder(RecoveryPoints model) {
                this.recoveryPoint = model.recoveryPoint;
            } 

            /**
             * recoveryPoint.
             */
            public Builder recoveryPoint(java.util.List<RecoveryPoint> recoveryPoint) {
                this.recoveryPoint = recoveryPoint;
                return this;
            }

            public RecoveryPoints build() {
                return new RecoveryPoints(this);
            } 

        } 

    }
}
