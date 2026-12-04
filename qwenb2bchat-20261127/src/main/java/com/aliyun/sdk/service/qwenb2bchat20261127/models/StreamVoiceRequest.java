// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qwenb2bchat20261127.models;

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
 * {@link StreamVoiceRequest} extends {@link RequestModel}
 *
 * <p>StreamVoiceRequest</p>
 */
public class StreamVoiceRequest extends Request {
    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Access")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWAccess;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Nonce")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWNonce;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Protocol")
    private String xGWProtocol;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Signature")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWSignature;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-GW-Timestamp")
    @com.aliyun.core.annotation.Validation(required = true)
    private String xGWTimestamp;

    @com.aliyun.core.annotation.Header
    @com.aliyun.core.annotation.NameInMap("X-Request-Id")
    private String xRequestId;

    private StreamVoiceRequest(Builder builder) {
        super(builder);
        this.xGWAccess = builder.xGWAccess;
        this.xGWNonce = builder.xGWNonce;
        this.xGWProtocol = builder.xGWProtocol;
        this.xGWSignature = builder.xGWSignature;
        this.xGWTimestamp = builder.xGWTimestamp;
        this.xRequestId = builder.xRequestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static StreamVoiceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return xGWAccess
     */
    public String getXGWAccess() {
        return this.xGWAccess;
    }

    /**
     * @return xGWNonce
     */
    public String getXGWNonce() {
        return this.xGWNonce;
    }

    /**
     * @return xGWProtocol
     */
    public String getXGWProtocol() {
        return this.xGWProtocol;
    }

    /**
     * @return xGWSignature
     */
    public String getXGWSignature() {
        return this.xGWSignature;
    }

    /**
     * @return xGWTimestamp
     */
    public String getXGWTimestamp() {
        return this.xGWTimestamp;
    }

    /**
     * @return xRequestId
     */
    public String getXRequestId() {
        return this.xRequestId;
    }

    public static final class Builder extends Request.Builder<StreamVoiceRequest, Builder> {
        private String xGWAccess; 
        private String xGWNonce; 
        private String xGWProtocol; 
        private String xGWSignature; 
        private String xGWTimestamp; 
        private String xRequestId; 

        private Builder() {
            super();
        } 

        private Builder(StreamVoiceRequest request) {
            super(request);
            this.xGWAccess = request.xGWAccess;
            this.xGWNonce = request.xGWNonce;
            this.xGWProtocol = request.xGWProtocol;
            this.xGWSignature = request.xGWSignature;
            this.xGWTimestamp = request.xGWTimestamp;
            this.xRequestId = request.xRequestId;
        } 

        /**
         * <p>Required for handshake. The AccessKey ID of the business gateway, used to identify the tenant and credentials. Its purpose differs from the Alibaba Cloud API AccessKey ID. The AccessKey secret of the business gateway is used only on the client side to calculate the signature and is not sent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>your-gateway-access-key</p>
         */
        public Builder xGWAccess(String xGWAccess) {
            this.putHeaderParameter("X-GW-Access", xGWAccess);
            this.xGWAccess = xGWAccess;
            return this;
        }

        /**
         * <p>Required for handshake. A one-time random string. The original value participates in the business signature. It is regenerated for each reconnection and the original handshake signature cannot be replayed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>52dfc129-d1be-49c9-9e14-09590d878b2a</p>
         */
        public Builder xGWNonce(String xGWNonce) {
            this.putHeaderParameter("X-GW-Nonce", xGWNonce);
            this.xGWNonce = xGWNonce;
            return this;
        }

        /**
         * <p>Optional. To use the current public lower camel case field protocol, pass aliyun-roa. When omitted, the legacy compatible protocol with different field naming is used. The selection made during the handshake applies to the current connection and cannot be switched in subsequent frames. This header does not participate in X-GW signing.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun-roa</p>
         */
        public Builder xGWProtocol(String xGWProtocol) {
            this.putHeaderParameter("X-GW-Protocol", xGWProtocol);
            this.xGWProtocol = xGWProtocol;
            return this;
        }

        /**
         * <p>Required for handshake. A 64-character lowercase hexadecimal HMAC-SHA256 signature. The string to sign consists of GET, the actual path, the canonicalized actual query, the lowercase SHA-256 digest of the empty request body, the timestamp, and the nonce, joined by line breaks. The UTF-8 bytes of the string to sign are signed by using the AccessKey secret of the business gateway. The Alibaba Cloud API signature is generated separately.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0000000000000000000000000000000000000000000000000000000000000000</p>
         */
        public Builder xGWSignature(String xGWSignature) {
            this.putHeaderParameter("X-GW-Signature", xGWSignature);
            this.xGWSignature = xGWSignature;
            return this;
        }

        /**
         * <p>Required for handshake. The numeric string of the current Unix millisecond timestamp. The original value participates in the business signature. The signature is recalculated after each reconnection update.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1800000000000</p>
         */
        public Builder xGWTimestamp(String xGWTimestamp) {
            this.putHeaderParameter("X-GW-Timestamp", xGWTimestamp);
            this.xGWTimestamp = xGWTimestamp;
            return this;
        }

        /**
         * <p>Optional. A connection-level correlation ID. When omitted, a server-side diagnostic ID is generated. When explicitly provided, only one 1-128 character [A-Za-z0-9._:-] string is allowed. The gw-ingress- prefix is reserved for the service. An HTTP 400 error is returned if the format is invalid or multiple values are provided. The business request ID for each turn uses run-task.communication.requestId.</p>
         * 
         * <strong>example:</strong>
         * <p>voice-connection-001</p>
         */
        public Builder xRequestId(String xRequestId) {
            this.putHeaderParameter("X-Request-Id", xRequestId);
            this.xRequestId = xRequestId;
            return this;
        }

        @Override
        public StreamVoiceRequest build() {
            return new StreamVoiceRequest(this);
        } 

    } 

}
