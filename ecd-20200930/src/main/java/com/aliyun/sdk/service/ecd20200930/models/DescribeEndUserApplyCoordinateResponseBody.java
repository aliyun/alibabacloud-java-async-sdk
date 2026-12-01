// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ecd20200930.models;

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
 * {@link DescribeEndUserApplyCoordinateResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeEndUserApplyCoordinateResponseBody</p>
 */
public class DescribeEndUserApplyCoordinateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DesktopApplyCoordinateModels")
    private java.util.List<DesktopApplyCoordinateModels> desktopApplyCoordinateModels;

    @com.aliyun.core.annotation.NameInMap("DesktopGroupApplyCoordinateModels")
    private java.util.List<DesktopGroupApplyCoordinateModels> desktopGroupApplyCoordinateModels;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeEndUserApplyCoordinateResponseBody(Builder builder) {
        this.desktopApplyCoordinateModels = builder.desktopApplyCoordinateModels;
        this.desktopGroupApplyCoordinateModels = builder.desktopGroupApplyCoordinateModels;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeEndUserApplyCoordinateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return desktopApplyCoordinateModels
     */
    public java.util.List<DesktopApplyCoordinateModels> getDesktopApplyCoordinateModels() {
        return this.desktopApplyCoordinateModels;
    }

    /**
     * @return desktopGroupApplyCoordinateModels
     */
    public java.util.List<DesktopGroupApplyCoordinateModels> getDesktopGroupApplyCoordinateModels() {
        return this.desktopGroupApplyCoordinateModels;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<DesktopApplyCoordinateModels> desktopApplyCoordinateModels; 
        private java.util.List<DesktopGroupApplyCoordinateModels> desktopGroupApplyCoordinateModels; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeEndUserApplyCoordinateResponseBody model) {
            this.desktopApplyCoordinateModels = model.desktopApplyCoordinateModels;
            this.desktopGroupApplyCoordinateModels = model.desktopGroupApplyCoordinateModels;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The end users of cloud desktops who apply for coordination.</p>
         */
        public Builder desktopApplyCoordinateModels(java.util.List<DesktopApplyCoordinateModels> desktopApplyCoordinateModels) {
            this.desktopApplyCoordinateModels = desktopApplyCoordinateModels;
            return this;
        }

        /**
         * <p>The end users of cloud desktop groups who apply for coordination.</p>
         */
        public Builder desktopGroupApplyCoordinateModels(java.util.List<DesktopGroupApplyCoordinateModels> desktopGroupApplyCoordinateModels) {
            this.desktopGroupApplyCoordinateModels = desktopGroupApplyCoordinateModels;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>062B1439-709A-580E-85DF-CE97A1560565</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeEndUserApplyCoordinateResponseBody build() {
            return new DescribeEndUserApplyCoordinateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeEndUserApplyCoordinateResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeEndUserApplyCoordinateResponseBody</p>
     */
    public static class DesktopApplyCoordinateModels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplyCoordinateTime")
        private Long applyCoordinateTime;

        @com.aliyun.core.annotation.NameInMap("DesktopId")
        private String desktopId;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        private DesktopApplyCoordinateModels(Builder builder) {
            this.applyCoordinateTime = builder.applyCoordinateTime;
            this.desktopId = builder.desktopId;
            this.endUserId = builder.endUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DesktopApplyCoordinateModels create() {
            return builder().build();
        }

        /**
         * @return applyCoordinateTime
         */
        public Long getApplyCoordinateTime() {
            return this.applyCoordinateTime;
        }

        /**
         * @return desktopId
         */
        public String getDesktopId() {
            return this.desktopId;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        public static final class Builder {
            private Long applyCoordinateTime; 
            private String desktopId; 
            private String endUserId; 

            private Builder() {
            } 

            private Builder(DesktopApplyCoordinateModels model) {
                this.applyCoordinateTime = model.applyCoordinateTime;
                this.desktopId = model.desktopId;
                this.endUserId = model.endUserId;
            } 

            /**
             * <p>The time when end users of cloud desktops apply for coordination</p>
             * 
             * <strong>example:</strong>
             * <p>1678794261000</p>
             */
            public Builder applyCoordinateTime(Long applyCoordinateTime) {
                this.applyCoordinateTime = applyCoordinateTime;
                return this;
            }

            /**
             * <p>The ID of the cloud desktop.</p>
             * 
             * <strong>example:</strong>
             * <p>ecd-0q4zkk8c4fn2ivvu9</p>
             */
            public Builder desktopId(String desktopId) {
                this.desktopId = desktopId;
                return this;
            }

            /**
             * <p>The ID of the end user.</p>
             * 
             * <strong>example:</strong>
             * <p>Alice</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            public DesktopApplyCoordinateModels build() {
                return new DesktopApplyCoordinateModels(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeEndUserApplyCoordinateResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeEndUserApplyCoordinateResponseBody</p>
     */
    public static class DesktopGroupApplyCoordinateModels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplyCoordinateTime")
        private Long applyCoordinateTime;

        @com.aliyun.core.annotation.NameInMap("DesktopId")
        private String desktopId;

        @com.aliyun.core.annotation.NameInMap("EndUserId")
        private String endUserId;

        private DesktopGroupApplyCoordinateModels(Builder builder) {
            this.applyCoordinateTime = builder.applyCoordinateTime;
            this.desktopId = builder.desktopId;
            this.endUserId = builder.endUserId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DesktopGroupApplyCoordinateModels create() {
            return builder().build();
        }

        /**
         * @return applyCoordinateTime
         */
        public Long getApplyCoordinateTime() {
            return this.applyCoordinateTime;
        }

        /**
         * @return desktopId
         */
        public String getDesktopId() {
            return this.desktopId;
        }

        /**
         * @return endUserId
         */
        public String getEndUserId() {
            return this.endUserId;
        }

        public static final class Builder {
            private Long applyCoordinateTime; 
            private String desktopId; 
            private String endUserId; 

            private Builder() {
            } 

            private Builder(DesktopGroupApplyCoordinateModels model) {
                this.applyCoordinateTime = model.applyCoordinateTime;
                this.desktopId = model.desktopId;
                this.endUserId = model.endUserId;
            } 

            /**
             * <p>The time when end users of cloud desktop groups apply for coordination</p>
             * 
             * <strong>example:</strong>
             * <p>1678794261000</p>
             */
            public Builder applyCoordinateTime(Long applyCoordinateTime) {
                this.applyCoordinateTime = applyCoordinateTime;
                return this;
            }

            /**
             * <p>The ID of the cloud desktop.</p>
             * 
             * <strong>example:</strong>
             * <p>ecd-4gb23xig4bg5smuyd</p>
             */
            public Builder desktopId(String desktopId) {
                this.desktopId = desktopId;
                return this;
            }

            /**
             * <p>The ID of the end user.</p>
             * 
             * <strong>example:</strong>
             * <p>Alice</p>
             */
            public Builder endUserId(String endUserId) {
                this.endUserId = endUserId;
                return this;
            }

            public DesktopGroupApplyCoordinateModels build() {
                return new DesktopGroupApplyCoordinateModels(this);
            } 

        } 

    }
}
