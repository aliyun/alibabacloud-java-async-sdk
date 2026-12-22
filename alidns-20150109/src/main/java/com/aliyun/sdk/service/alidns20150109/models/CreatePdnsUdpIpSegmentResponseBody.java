// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link CreatePdnsUdpIpSegmentResponseBody} extends {@link TeaModel}
 *
 * <p>CreatePdnsUdpIpSegmentResponseBody</p>
 */
public class CreatePdnsUdpIpSegmentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ValidMessage")
    private String validMessage;

    private CreatePdnsUdpIpSegmentResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.validMessage = builder.validMessage;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreatePdnsUdpIpSegmentResponseBody create() {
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
     * @return validMessage
     */
    public String getValidMessage() {
        return this.validMessage;
    }

    public static final class Builder {
        private String requestId; 
        private String validMessage; 

        private Builder() {
        } 

        private Builder(CreatePdnsUdpIpSegmentResponseBody model) {
            this.requestId = model.requestId;
            this.validMessage = model.validMessage;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>536E9CAD-DB30-4647-AC87-AA5CC38C5382</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The validation result code returned when the IP address range is created. This parameter is empty if the validation succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>PdnsUdpIpSegment.Ip.Overlapped</p>
         */
        public Builder validMessage(String validMessage) {
            this.validMessage = validMessage;
            return this;
        }

        public CreatePdnsUdpIpSegmentResponseBody build() {
            return new CreatePdnsUdpIpSegmentResponseBody(this);
        } 

    } 

}
