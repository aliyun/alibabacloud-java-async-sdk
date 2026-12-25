// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dyplsapi20170525.models;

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
 * {@link GetSecretAsrDetailRequest} extends {@link RequestModel}
 *
 * <p>GetSecretAsrDetailRequest</p>
 */
public class GetSecretAsrDetailRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String callId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CallTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String callTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PoolKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String poolKey;

    private GetSecretAsrDetailRequest(Builder builder) {
        super(builder);
        this.callId = builder.callId;
        this.callTime = builder.callTime;
        this.poolKey = builder.poolKey;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSecretAsrDetailRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return callId
     */
    public String getCallId() {
        return this.callId;
    }

    /**
     * @return callTime
     */
    public String getCallTime() {
        return this.callTime;
    }

    /**
     * @return poolKey
     */
    public String getPoolKey() {
        return this.poolKey;
    }

    public static final class Builder extends Request.Builder<GetSecretAsrDetailRequest, Builder> {
        private String callId; 
        private String callTime; 
        private String poolKey; 

        private Builder() {
            super();
        } 

        private Builder(GetSecretAsrDetailRequest request) {
            super(request);
            this.callId = request.callId;
            this.callTime = request.callTime;
            this.poolKey = request.poolKey;
        } 

        /**
         * <p>The ID of the call record, which is used to identify a call record.</p>
         * <p>You can obtain the ID by using one of the following methods:</p>
         * <ul>
         * <li>Go to the <a href="https://dyplsnext.console.aliyun.com/call">Call Record Query</a> page in the console to query and obtain the <strong>call record ID</strong>.</li>
         * <li>View the <strong>call_id</strong> field in the <strong>recording status report</strong> receipt message.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>225625****</p>
         */
        public Builder callId(String callId) {
            this.putQueryParameter("CallId", callId);
            this.callId = callId;
            return this;
        }

        /**
         * <p>The time when the call was initiated in the call record.</p>
         * <p>You can obtain the time by using one of the following methods:</p>
         * <ul>
         * <li>Go to the <a href="https://dyplsnext.console.aliyun.com/call">Call Record Query</a> page in the console to query and obtain the <strong>call initiation</strong> time in the <strong>Call Time</strong> column.</li>
         * <li>View the <strong>call_time</strong> field in the <strong>recording status report</strong> receipt message.</li>
         * </ul>
         * <blockquote>
         * <p>The <strong>CallTime</strong> parameter does not support timestamps.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2019-03-05 12:00:00</p>
         */
        public Builder callTime(String callTime) {
            this.putQueryParameter("CallTime", callTime);
            this.callTime = callTime;
            return this;
        }

        /**
         * <p>The key of the number pool.</p>
         * <p>You can obtain the key on the <a href="https://dyplsnext.console.aliyun.com/number-pool">Number Pool Management</a> page in the Phone Number Privacy Protection console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FC2267****</p>
         */
        public Builder poolKey(String poolKey) {
            this.putQueryParameter("PoolKey", poolKey);
            this.poolKey = poolKey;
            return this;
        }

        @Override
        public GetSecretAsrDetailRequest build() {
            return new GetSecretAsrDetailRequest(this);
        } 

    } 

}
