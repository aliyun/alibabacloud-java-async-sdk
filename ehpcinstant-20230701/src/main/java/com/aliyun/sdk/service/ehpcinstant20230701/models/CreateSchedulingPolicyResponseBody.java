// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ehpcinstant20230701.models;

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
 * {@link CreateSchedulingPolicyResponseBody} extends {@link TeaModel}
 *
 * <p>CreateSchedulingPolicyResponseBody</p>
 */
public class CreateSchedulingPolicyResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SchedulingPolicyId")
    private String schedulingPolicyId;

    private CreateSchedulingPolicyResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.schedulingPolicyId = builder.schedulingPolicyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSchedulingPolicyResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return schedulingPolicyId
     */
    public String getSchedulingPolicyId() {
        return this.schedulingPolicyId;
    }

    public static final class Builder {
        private String requestId; 
        private String schedulingPolicyId; 

        private Builder() {
        } 

        private Builder(CreateSchedulingPolicyResponseBody model) {
            this.requestId = model.requestId;
            this.schedulingPolicyId = model.schedulingPolicyId;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the scheduling policy.</p>
         * 
         * <strong>example:</strong>
         * <p>policy-xxxx</p>
         */
        public Builder schedulingPolicyId(String schedulingPolicyId) {
            this.schedulingPolicyId = schedulingPolicyId;
            return this;
        }

        public CreateSchedulingPolicyResponseBody build() {
            return new CreateSchedulingPolicyResponseBody(this);
        } 

    } 

}
