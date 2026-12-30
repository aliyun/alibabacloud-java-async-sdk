// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.promotion20161220.models;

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
 * {@link CheckCodeRequest} extends {@link RequestModel}
 *
 * <p>CheckCodeRequest</p>
 */
public class CheckCodeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("aliuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long aliuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("code")
    @com.aliyun.core.annotation.Validation(required = true)
    private String code;

    private CheckCodeRequest(Builder builder) {
        super(builder);
        this.aliuid = builder.aliuid;
        this.code = builder.code;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CheckCodeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return aliuid
     */
    public Long getAliuid() {
        return this.aliuid;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    public static final class Builder extends Request.Builder<CheckCodeRequest, Builder> {
        private Long aliuid; 
        private String code; 

        private Builder() {
            super();
        } 

        private Builder(CheckCodeRequest request) {
            super(request);
            this.aliuid = request.aliuid;
            this.code = request.code;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder aliuid(Long aliuid) {
            this.putQueryParameter("aliuid", aliuid);
            this.aliuid = aliuid;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder code(String code) {
            this.putQueryParameter("code", code);
            this.code = code;
            return this;
        }

        @Override
        public CheckCodeRequest build() {
            return new CheckCodeRequest(this);
        } 

    } 

}
