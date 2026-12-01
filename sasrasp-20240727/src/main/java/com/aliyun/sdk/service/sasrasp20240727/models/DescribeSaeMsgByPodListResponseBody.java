// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sasrasp20240727.models;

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
 * {@link DescribeSaeMsgByPodListResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSaeMsgByPodListResponseBody</p>
 */
public class DescribeSaeMsgByPodListResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PodAccessRaspList")
    private java.util.List<PodAccessRaspList> podAccessRaspList;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private DescribeSaeMsgByPodListResponseBody(Builder builder) {
        this.podAccessRaspList = builder.podAccessRaspList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSaeMsgByPodListResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return podAccessRaspList
     */
    public java.util.List<PodAccessRaspList> getPodAccessRaspList() {
        return this.podAccessRaspList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<PodAccessRaspList> podAccessRaspList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(DescribeSaeMsgByPodListResponseBody model) {
            this.podAccessRaspList = model.podAccessRaspList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of RASP accessed states of the SAE instance pods.</p>
         */
        public Builder podAccessRaspList(java.util.List<PodAccessRaspList> podAccessRaspList) {
            this.podAccessRaspList = podAccessRaspList;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DF0B5683-6BD3-5FDC-AC67-774F8414DF0A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public DescribeSaeMsgByPodListResponseBody build() {
            return new DescribeSaeMsgByPodListResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSaeMsgByPodListResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSaeMsgByPodListResponseBody</p>
     */
    public static class PodAccessRaspList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccessRaspState")
        private Boolean accessRaspState;

        @com.aliyun.core.annotation.NameInMap("PodId")
        private String podId;

        private PodAccessRaspList(Builder builder) {
            this.accessRaspState = builder.accessRaspState;
            this.podId = builder.podId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PodAccessRaspList create() {
            return builder().build();
        }

        /**
         * @return accessRaspState
         */
        public Boolean getAccessRaspState() {
            return this.accessRaspState;
        }

        /**
         * @return podId
         */
        public String getPodId() {
            return this.podId;
        }

        public static final class Builder {
            private Boolean accessRaspState; 
            private String podId; 

            private Builder() {
            } 

            private Builder(PodAccessRaspList model) {
                this.accessRaspState = model.accessRaspState;
                this.podId = model.podId;
            } 

            /**
             * <p>Indicates whether the pod is integrated with Runtime Application Self-Protection (RASP). Valid values:</p>
             * <ul>
             * <li>true: Integrated.</li>
             * <li>false: Not integrated.</li>
             * </ul>
             */
            public Builder accessRaspState(Boolean accessRaspState) {
                this.accessRaspState = accessRaspState;
                return this;
            }

            /**
             * <p>The pod UID of the SAE instance.</p>
             * 
             * <strong>example:</strong>
             * <p>pod-id-test</p>
             */
            public Builder podId(String podId) {
                this.podId = podId;
                return this;
            }

            public PodAccessRaspList build() {
                return new PodAccessRaspList(this);
            } 

        } 

    }
}
