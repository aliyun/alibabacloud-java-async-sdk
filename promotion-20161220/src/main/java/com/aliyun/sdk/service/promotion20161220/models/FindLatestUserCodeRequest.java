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
 * {@link FindLatestUserCodeRequest} extends {@link RequestModel}
 *
 * <p>FindLatestUserCodeRequest</p>
 */
public class FindLatestUserCodeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("aliuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long aliuid;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("definitionCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String definitionCode;

    private FindLatestUserCodeRequest(Builder builder) {
        super(builder);
        this.aliuid = builder.aliuid;
        this.definitionCode = builder.definitionCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FindLatestUserCodeRequest create() {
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
     * @return definitionCode
     */
    public String getDefinitionCode() {
        return this.definitionCode;
    }

    public static final class Builder extends Request.Builder<FindLatestUserCodeRequest, Builder> {
        private Long aliuid; 
        private String definitionCode; 

        private Builder() {
            super();
        } 

        private Builder(FindLatestUserCodeRequest request) {
            super(request);
            this.aliuid = request.aliuid;
            this.definitionCode = request.definitionCode;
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
        public Builder definitionCode(String definitionCode) {
            this.putQueryParameter("definitionCode", definitionCode);
            this.definitionCode = definitionCode;
            return this;
        }

        @Override
        public FindLatestUserCodeRequest build() {
            return new FindLatestUserCodeRequest(this);
        } 

    } 

}
