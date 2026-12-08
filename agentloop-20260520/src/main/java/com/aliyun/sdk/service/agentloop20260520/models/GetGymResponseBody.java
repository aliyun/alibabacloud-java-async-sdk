// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link GetGymResponseBody} extends {@link TeaModel}
 *
 * <p>GetGymResponseBody</p>
 */
public class GetGymResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("gym")
    private Gym gym;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetGymResponseBody(Builder builder) {
        this.gym = builder.gym;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetGymResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return gym
     */
    public Gym getGym() {
        return this.gym;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Gym gym; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetGymResponseBody model) {
            this.gym = model.gym;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The gym details. The asset snapshot content is returned based on the value of the includeAssets parameter.</p>
         */
        public Builder gym(Gym gym) {
            this.gym = gym;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetGymResponseBody build() {
            return new GetGymResponseBody(this);
        } 

    } 

}
