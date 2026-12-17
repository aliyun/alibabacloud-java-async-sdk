// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20180501.models;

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
 * {@link SmsConversionRequest} extends {@link RequestModel}
 *
 * <p>SmsConversionRequest</p>
 */
public class SmsConversionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ConversionTime")
    private Long conversionTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Delivered")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean delivered;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MessageId")
    private String messageId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("To")
    private String to;

    private SmsConversionRequest(Builder builder) {
        super(builder);
        this.conversionTime = builder.conversionTime;
        this.delivered = builder.delivered;
        this.messageId = builder.messageId;
        this.to = builder.to;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SmsConversionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conversionTime
     */
    public Long getConversionTime() {
        return this.conversionTime;
    }

    /**
     * @return delivered
     */
    public Boolean getDelivered() {
        return this.delivered;
    }

    /**
     * @return messageId
     */
    public String getMessageId() {
        return this.messageId;
    }

    /**
     * @return to
     */
    public String getTo() {
        return this.to;
    }

    public static final class Builder extends Request.Builder<SmsConversionRequest, Builder> {
        private Long conversionTime; 
        private Boolean delivered; 
        private String messageId; 
        private String to; 

        private Builder() {
            super();
        } 

        private Builder(SmsConversionRequest request) {
            super(request);
            this.conversionTime = request.conversionTime;
            this.delivered = request.delivered;
            this.messageId = request.messageId;
            this.to = request.to;
        } 

        /**
         * <p>The timestamp when the message was delivered to the recipient. The value must be a UNIX timestamp in milliseconds.</p>
         * <ul>
         * <li><p>If you do not specify this parameter, the current timestamp is used by default.</p>
         * </li>
         * <li><p>If you specify this parameter, the timestamp must be later than the time when the message was sent and earlier than the current timestamp.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1349055900000</p>
         */
        public Builder conversionTime(Long conversionTime) {
            this.putQueryParameter("ConversionTime", conversionTime);
            this.conversionTime = conversionTime;
            return this;
        }

        /**
         * <p>Specifies whether the user replied to the message you sent. Set this parameter to true if the user replied to the message. Otherwise, set this parameter to false.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder delivered(Boolean delivered) {
            this.putQueryParameter("Delivered", delivered);
            this.delivered = delivered;
            return this;
        }

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1008030300****</p>
         */
        public Builder messageId(String messageId) {
            this.putQueryParameter("MessageId", messageId);
            this.messageId = messageId;
            return this;
        }

        /**
         * <p>The phone number of the recipient. The number must be in the format of country code + phone number. For more information about country codes, see <a href="https://help.aliyun.com/document_detail/158400.html">Country codes</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>8521245567****</p>
         */
        public Builder to(String to) {
            this.putQueryParameter("To", to);
            this.to = to;
            return this;
        }

        @Override
        public SmsConversionRequest build() {
            return new SmsConversionRequest(this);
        } 

    } 

}
