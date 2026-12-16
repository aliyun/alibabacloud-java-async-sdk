// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataworks_public20240518.models;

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
 * {@link CreateIdentifyCredentialRequest} extends {@link RequestModel}
 *
 * <p>CreateIdentifyCredentialRequest</p>
 */
public class CreateIdentifyCredentialRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IdentifyCredential")
    private IdentifyCredential identifyCredential;

    private CreateIdentifyCredentialRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.identifyCredential = builder.identifyCredential;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateIdentifyCredentialRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return identifyCredential
     */
    public IdentifyCredential getIdentifyCredential() {
        return this.identifyCredential;
    }

    public static final class Builder extends Request.Builder<CreateIdentifyCredentialRequest, Builder> {
        private String regionId; 
        private IdentifyCredential identifyCredential; 

        private Builder() {
            super();
        } 

        private Builder(CreateIdentifyCredentialRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.identifyCredential = request.identifyCredential;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>Required when creating an identity credential. You must specify <code>UserId</code> (the DataWorks user ID of the target user), <code>UserType</code>, and <code>DataSource</code>. In <code>DataSource</code>, <code>Type</code>, <code>Role</code>, <code>UserName</code>, <code>Password</code>, and <code>InstanceId</code> are required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;UserId&quot;: &quot;1234567890123456&quot;,
         *   &quot;UserType&quot;: &quot;SubAccount&quot;,
         *   &quot;DataSource&quot;: {
         *     &quot;Type&quot;: &quot;starrocks&quot;,
         *     &quot;Role&quot;: &quot;RegularUser&quot;,
         *     &quot;UserName&quot;: &quot;example_user&quot;,
         *     &quot;Password&quot;: &quot;Example-Password-123!&quot;,
         *     &quot;InstanceId&quot;: &quot;710000000001&quot;
         *   }
         * }</p>
         */
        public Builder identifyCredential(IdentifyCredential identifyCredential) {
            String identifyCredentialShrink = shrink(identifyCredential, "IdentifyCredential", "json");
            this.putBodyParameter("IdentifyCredential", identifyCredentialShrink);
            this.identifyCredential = identifyCredential;
            return this;
        }

        @Override
        public CreateIdentifyCredentialRequest build() {
            return new CreateIdentifyCredentialRequest(this);
        } 

    } 

}
