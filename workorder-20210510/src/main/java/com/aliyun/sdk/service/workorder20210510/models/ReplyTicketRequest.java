// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.workorder20210510.models;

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
 * {@link ReplyTicketRequest} extends {@link RequestModel}
 *
 * <p>ReplyTicketRequest</p>
 */
public class ReplyTicketRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Content")
    @com.aliyun.core.annotation.Validation(required = true)
    private String content;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SecContent")
    private String secContent;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TicketId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ticketId;

    private ReplyTicketRequest(Builder builder) {
        super(builder);
        this.content = builder.content;
        this.secContent = builder.secContent;
        this.ticketId = builder.ticketId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ReplyTicketRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return secContent
     */
    public String getSecContent() {
        return this.secContent;
    }

    /**
     * @return ticketId
     */
    public String getTicketId() {
        return this.ticketId;
    }

    public static final class Builder extends Request.Builder<ReplyTicketRequest, Builder> {
        private String content; 
        private String secContent; 
        private String ticketId; 

        private Builder() {
            super();
        } 

        private Builder(ReplyTicketRequest request) {
            super(request);
            this.content = request.content;
            this.secContent = request.secContent;
            this.ticketId = request.ticketId;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder content(String content) {
            this.putBodyParameter("Content", content);
            this.content = content;
            return this;
        }

        /**
         * SecContent.
         */
        public Builder secContent(String secContent) {
            this.putBodyParameter("SecContent", secContent);
            this.secContent = secContent;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder ticketId(String ticketId) {
            this.putBodyParameter("TicketId", ticketId);
            this.ticketId = ticketId;
            return this;
        }

        @Override
        public ReplyTicketRequest build() {
            return new ReplyTicketRequest(this);
        } 

    } 

}
