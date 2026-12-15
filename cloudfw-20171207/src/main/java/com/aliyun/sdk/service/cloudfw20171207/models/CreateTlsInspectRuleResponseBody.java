// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudfw20171207.models;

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
 * {@link CreateTlsInspectRuleResponseBody} extends {@link TeaModel}
 *
 * <p>CreateTlsInspectRuleResponseBody</p>
 */
public class CreateTlsInspectRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleId")
    private String tlsInspectRuleId;

    private CreateTlsInspectRuleResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.tlsInspectRuleId = builder.tlsInspectRuleId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateTlsInspectRuleResponseBody create() {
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
     * @return tlsInspectRuleId
     */
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

    public static final class Builder {
        private String requestId; 
        private String tlsInspectRuleId; 

        private Builder() {
        } 

        private Builder(CreateTlsInspectRuleResponseBody model) {
            this.requestId = model.requestId;
            this.tlsInspectRuleId = model.tlsInspectRuleId;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>0DC783F1-B3A7-578D-8A63-*****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the TLS inspection policy.</p>
         * 
         * <strong>example:</strong>
         * <p>tir-ed0db721f9*****ab262</p>
         */
        public Builder tlsInspectRuleId(String tlsInspectRuleId) {
            this.tlsInspectRuleId = tlsInspectRuleId;
            return this;
        }

        public CreateTlsInspectRuleResponseBody build() {
            return new CreateTlsInspectRuleResponseBody(this);
        } 

    } 

}
