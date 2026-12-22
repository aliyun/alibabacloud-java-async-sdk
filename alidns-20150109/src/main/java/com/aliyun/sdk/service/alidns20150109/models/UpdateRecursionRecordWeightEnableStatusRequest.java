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
 * {@link UpdateRecursionRecordWeightEnableStatusRequest} extends {@link RequestModel}
 *
 * <p>UpdateRecursionRecordWeightEnableStatusRequest</p>
 */
public class UpdateRecursionRecordWeightEnableStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableStatus")
    private String enableStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RequestSource")
    private String requestSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rr")
    private String rr;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ZoneId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String zoneId;

    private UpdateRecursionRecordWeightEnableStatusRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.enableStatus = builder.enableStatus;
        this.requestSource = builder.requestSource;
        this.rr = builder.rr;
        this.type = builder.type;
        this.zoneId = builder.zoneId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateRecursionRecordWeightEnableStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return enableStatus
     */
    public String getEnableStatus() {
        return this.enableStatus;
    }

    /**
     * @return requestSource
     */
    public String getRequestSource() {
        return this.requestSource;
    }

    /**
     * @return rr
     */
    public String getRr() {
        return this.rr;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return zoneId
     */
    public String getZoneId() {
        return this.zoneId;
    }

    public static final class Builder extends Request.Builder<UpdateRecursionRecordWeightEnableStatusRequest, Builder> {
        private String clientToken; 
        private String enableStatus; 
        private String requestSource; 
        private String rr; 
        private String type; 
        private String zoneId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateRecursionRecordWeightEnableStatusRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.enableStatus = request.enableStatus;
            this.requestSource = request.requestSource;
            this.rr = request.rr;
            this.type = request.type;
            this.zoneId = request.zoneId;
        } 

        /**
         * <p>A client token that is used to ensure the idempotence of a request. The client generates the value of this parameter. The value must be unique for each request and can be up to 64 ASCII characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>21079fa016944979537637959d09bc</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to enable the weight algorithm. Valid values: **enable** and **disable**.</p>
         * 
         * <strong>example:</strong>
         * <p>enable</p>
         */
        public Builder enableStatus(String enableStatus) {
            this.putQueryParameter("EnableStatus", enableStatus);
            this.enableStatus = enableStatus;
            return this;
        }

        /**
         * <p>The DNS resolution line. The default value is <strong>default</strong>. For more information, see <a href="https://help.aliyun.com/document_detail/29807.html">DNS resolution lines</a>.</p>
         * <p>&lt;props=&quot;china&quot;&gt;</p>
         * <p><a href="https://help.aliyun.com/document_detail/29807.html">Resolution Line Enumeration</a></p>
         * <p>&lt;props=&quot;intl&quot;&gt;</p>
         * <p><a href="https://www.alibabacloud.com/help/zh/doc-detail/29807.htm">Enumeration of DNS record lines</a></p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder requestSource(String requestSource) {
            this.putQueryParameter("RequestSource", requestSource);
            this.requestSource = requestSource;
            return this;
        }

        /**
         * <p>The host record.</p>
         * 
         * <strong>example:</strong>
         * <p>www</p>
         */
        public Builder rr(String rr) {
            this.putQueryParameter("Rr", rr);
            this.rr = rr;
            return this;
        }

        /**
         * <p>The type of the DNS record. The following types are supported: **A**, which maps a domain name to an IPv4 address. **AAAA**, which maps a domain name to an IPv6 address. **CNAME**, an alias record that points a domain name to another domain name. **MX**, a mail exchanger record that points a domain name to a mail server address. **TXT**, an arbitrary, human-readable text DNS record. **SRV**, a service record that identifies a server that provides a specific service, commonly used for directory management in Microsoft systems.</p>
         * 
         * <strong>example:</strong>
         * <p>A</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("Type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The zone ID for the domain name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>176432424234</p>
         */
        public Builder zoneId(String zoneId) {
            this.putQueryParameter("ZoneId", zoneId);
            this.zoneId = zoneId;
            return this;
        }

        @Override
        public UpdateRecursionRecordWeightEnableStatusRequest build() {
            return new UpdateRecursionRecordWeightEnableStatusRequest(this);
        } 

    } 

}
