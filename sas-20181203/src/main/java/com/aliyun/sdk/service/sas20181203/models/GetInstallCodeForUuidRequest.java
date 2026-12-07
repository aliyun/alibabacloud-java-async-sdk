// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetInstallCodeForUuidRequest} extends {@link RequestModel}
 *
 * <p>GetInstallCodeForUuidRequest</p>
 */
public class GetInstallCodeForUuidRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuid")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuid;

    private GetInstallCodeForUuidRequest(Builder builder) {
        super(builder);
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetInstallCodeForUuidRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<GetInstallCodeForUuidRequest, Builder> {
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(GetInstallCodeForUuidRequest request) {
            super(request);
            this.uuid = request.uuid;
        } 

        /**
         * <p>The UUID of the server whose client installation code you want to query.</p>
         * <blockquote>
         * <p>You can call the <a href="~~DescribeCloudCenterInstances~~">DescribeCloudCenterInstances</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>Note: This operation supports only assets from third-party cloud providers (assets whose Vendor is not ALIYUN, OUT, or IDC, such as Tencent Cloud, Huawei Cloud, AWS, Azure, and Volcengine). If you specify the UUID of an Alibaba Cloud ECS instance, an on-premises IDC asset, or an OUT asset, the system returns the IllegalParameter error (HTTP 400, error code -101). You do not need to call the AddInstallCode operation to create an installation code in advance. If the asset does not have a valid installation code, the system automatically creates one.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eae0b46e-2155-422e-9565-ecc52c69****</p>
         */
        public Builder uuid(String uuid) {
            this.putQueryParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public GetInstallCodeForUuidRequest build() {
            return new GetInstallCodeForUuidRequest(this);
        } 

    } 

}
