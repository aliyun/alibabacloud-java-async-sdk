// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link QueryCardSmsTemplateRequest} extends {@link RequestModel}
 *
 * <p>QueryCardSmsTemplateRequest</p>
 */
public class QueryCardSmsTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateCode;

    private QueryCardSmsTemplateRequest(Builder builder) {
        super(builder);
        this.templateCode = builder.templateCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryCardSmsTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    public static final class Builder extends Request.Builder<QueryCardSmsTemplateRequest, Builder> {
        private String templateCode; 

        private Builder() {
            super();
        } 

        private Builder(QueryCardSmsTemplateRequest request) {
            super(request);
            this.templateCode = request.templateCode;
        } 

        /**
         * <p>The code of the card message template. Valid values:</p>
         * <ul>
         * <li><p>The value of the <strong>TemplateCode</strong> response parameter returned after you call the <a href="~~CreateCardSmsTemplate~~">CreateCardSmsTemplate</a> operation is the code of the newly created card message template.</p>
         * </li>
         * <li><p>You can also log on to the console and go to the <a href="https://dysms.console.aliyun.com/domestic/card">China Card Messages</a> page to view the card message template code on the <strong>Template Management</strong> tab.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS_2****</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        @Override
        public QueryCardSmsTemplateRequest build() {
            return new QueryCardSmsTemplateRequest(this);
        } 

    } 

}
