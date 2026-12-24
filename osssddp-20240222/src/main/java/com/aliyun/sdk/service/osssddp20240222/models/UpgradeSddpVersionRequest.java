// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.osssddp20240222.models;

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
 * {@link UpgradeSddpVersionRequest} extends {@link RequestModel}
 *
 * <p>UpgradeSddpVersionRequest</p>
 */
public class UpgradeSddpVersionRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssVersion")
    @com.aliyun.core.annotation.Validation(maximum = 2)
    private Integer ossVersion;

    private UpgradeSddpVersionRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.ossVersion = builder.ossVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpgradeSddpVersionRequest create() {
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
     * @return ossVersion
     */
    public Integer getOssVersion() {
        return this.ossVersion;
    }

    public static final class Builder extends Request.Builder<UpgradeSddpVersionRequest, Builder> {
        private String clientToken; 
        private Integer ossVersion; 

        private Builder() {
            super();
        } 

        private Builder(UpgradeSddpVersionRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.ossVersion = request.ossVersion;
        } 

        /**
         * <p>The idempotency parameter. <strong>[Deprecated]</strong></p>
         * 
         * <strong>example:</strong>
         * <ul>
         * <li></li>
         * </ul>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The version number to upgrade to.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder ossVersion(Integer ossVersion) {
            this.putQueryParameter("OssVersion", ossVersion);
            this.ossVersion = ossVersion;
            return this;
        }

        @Override
        public UpgradeSddpVersionRequest build() {
            return new UpgradeSddpVersionRequest(this);
        } 

    } 

}
