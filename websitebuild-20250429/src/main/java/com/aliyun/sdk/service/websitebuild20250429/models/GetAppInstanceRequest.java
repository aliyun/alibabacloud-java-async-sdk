// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link GetAppInstanceRequest} extends {@link RequestModel}
 *
 * <p>GetAppInstanceRequest</p>
 */
public class GetAppInstanceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeInstanceLoginUrl")
    private Boolean includeInstanceLoginUrl;

    private GetAppInstanceRequest(Builder builder) {
        super(builder);
        this.bizId = builder.bizId;
        this.includeInstanceLoginUrl = builder.includeInstanceLoginUrl;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetAppInstanceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return includeInstanceLoginUrl
     */
    public Boolean getIncludeInstanceLoginUrl() {
        return this.includeInstanceLoginUrl;
    }

    public static final class Builder extends Request.Builder<GetAppInstanceRequest, Builder> {
        private String bizId; 
        private Boolean includeInstanceLoginUrl; 

        private Builder() {
            super();
        } 

        private Builder(GetAppInstanceRequest request) {
            super(request);
            this.bizId = request.bizId;
            this.includeInstanceLoginUrl = request.includeInstanceLoginUrl;
        } 

        /**
         * <p>The business ID.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20250801152639000005</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>Optional. Default value: false. If you explicitly set this parameter to true, you must specify BizId. Only the owner of the native instance can apply for a passwordless logon entry to the console.</p>
         */
        public Builder includeInstanceLoginUrl(Boolean includeInstanceLoginUrl) {
            this.putQueryParameter("IncludeInstanceLoginUrl", includeInstanceLoginUrl);
            this.includeInstanceLoginUrl = includeInstanceLoginUrl;
            return this;
        }

        @Override
        public GetAppInstanceRequest build() {
            return new GetAppInstanceRequest(this);
        } 

    } 

}
