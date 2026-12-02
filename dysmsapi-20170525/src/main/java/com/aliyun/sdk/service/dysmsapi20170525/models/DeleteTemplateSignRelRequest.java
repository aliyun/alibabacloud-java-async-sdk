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
 * {@link DeleteTemplateSignRelRequest} extends {@link RequestModel}
 *
 * <p>DeleteTemplateSignRelRequest</p>
 */
public class DeleteTemplateSignRelRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignNames")
    private String signNames;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    private DeleteTemplateSignRelRequest(Builder builder) {
        super(builder);
        this.signNames = builder.signNames;
        this.templateCode = builder.templateCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteTemplateSignRelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return signNames
     */
    public String getSignNames() {
        return this.signNames;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    public static final class Builder extends Request.Builder<DeleteTemplateSignRelRequest, Builder> {
        private String signNames; 
        private String templateCode; 

        private Builder() {
            super();
        } 

        private Builder(DeleteTemplateSignRelRequest request) {
            super(request);
            this.signNames = request.signNames;
            this.templateCode = request.templateCode;
        } 

        /**
         * <p>The signature names. Separate multiple signature names with commas (,).</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        public Builder signNames(String signNames) {
            this.putQueryParameter("SignNames", signNames);
            this.signNames = signNames;
            return this;
        }

        /**
         * <p>The template code.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS_10000****</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        @Override
        public DeleteTemplateSignRelRequest build() {
            return new DeleteTemplateSignRelRequest(this);
        } 

    } 

}
