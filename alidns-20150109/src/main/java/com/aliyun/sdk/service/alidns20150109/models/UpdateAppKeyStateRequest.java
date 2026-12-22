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
 * {@link UpdateAppKeyStateRequest} extends {@link RequestModel}
 *
 * <p>UpdateAppKeyStateRequest</p>
 */
public class UpdateAppKeyStateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppKeyId")
    private String appKeyId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("State")
    private String state;

    private UpdateAppKeyStateRequest(Builder builder) {
        super(builder);
        this.appKeyId = builder.appKeyId;
        this.lang = builder.lang;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateAppKeyStateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appKeyId
     */
    public String getAppKeyId() {
        return this.appKeyId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder extends Request.Builder<UpdateAppKeyStateRequest, Builder> {
        private String appKeyId; 
        private String lang; 
        private String state; 

        private Builder() {
            super();
        } 

        private Builder(UpdateAppKeyStateRequest request) {
            super(request);
            this.appKeyId = request.appKeyId;
            this.lang = request.lang;
            this.state = request.state;
        } 

        /**
         * <p>The ID of the public DNS AppKey to query or operate.</p>
         * 
         * <strong>example:</strong>
         * <p>123456_789012</p>
         */
        public Builder appKeyId(String appKeyId) {
            this.putQueryParameter("AppKeyId", appKeyId);
            this.appKeyId = appKeyId;
            return this;
        }

        /**
         * <p>Specifies the language for requests and responses. Valid values: zh for Chinese, en for English. Default value: zh.</p>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        /**
         * <p>The target status of the AppKey. Valid values: OPENED indicates that the AppKey is enabled, and CLOSED indicates that the AppKey is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>OPENED</p>
         */
        public Builder state(String state) {
            this.putQueryParameter("State", state);
            this.state = state;
            return this;
        }

        @Override
        public UpdateAppKeyStateRequest build() {
            return new UpdateAppKeyStateRequest(this);
        } 

    } 

}
