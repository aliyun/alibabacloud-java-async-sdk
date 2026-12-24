// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link SddpSyncAssetsResponseBody} extends {@link TeaModel}
 *
 * <p>SddpSyncAssetsResponseBody</p>
 */
public class SddpSyncAssetsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Accepted")
    private Boolean accepted;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private SddpSyncAssetsResponseBody(Builder builder) {
        this.accepted = builder.accepted;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SddpSyncAssetsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accepted
     */
    public Boolean getAccepted() {
        return this.accepted;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Boolean accepted; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(SddpSyncAssetsResponseBody model) {
            this.accepted = model.accepted;
            this.requestId = model.requestId;
        } 

        /**
         * <p>Indicates whether the asset synchronization request is accepted. A value of true indicates that the synchronization request has been sent and the assets will be updated subsequently.</p>
         */
        public Builder accepted(Boolean accepted) {
            this.accepted = accepted;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which can be used to query call records.</p>
         * 
         * <strong>example:</strong>
         * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public SddpSyncAssetsResponseBody build() {
            return new SddpSyncAssetsResponseBody(this);
        } 

    } 

}
