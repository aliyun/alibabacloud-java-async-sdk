// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.hdr20170925.models;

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
 * {@link DeleteProtectionGroupRequest} extends {@link RequestModel}
 *
 * <p>DeleteProtectionGroupRequest</p>
 */
public class DeleteProtectionGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String groupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SitePairId")
    private String sitePairId;

    private DeleteProtectionGroupRequest(Builder builder) {
        super(builder);
        this.groupId = builder.groupId;
        this.sitePairId = builder.sitePairId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteProtectionGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return groupId
     */
    public String getGroupId() {
        return this.groupId;
    }

    /**
     * @return sitePairId
     */
    public String getSitePairId() {
        return this.sitePairId;
    }

    public static final class Builder extends Request.Builder<DeleteProtectionGroupRequest, Builder> {
        private String groupId; 
        private String sitePairId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteProtectionGroupRequest request) {
            super(request);
            this.groupId = request.groupId;
            this.sitePairId = request.sitePairId;
        } 

        /**
         * <p>The ID of the protection group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pg-0006k0i2oc2uokiikou2</p>
         */
        public Builder groupId(String groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The ID of the site pair.</p>
         * 
         * <strong>example:</strong>
         * <p>s-0000000000001</p>
         */
        public Builder sitePairId(String sitePairId) {
            this.putBodyParameter("SitePairId", sitePairId);
            this.sitePairId = sitePairId;
            return this;
        }

        @Override
        public DeleteProtectionGroupRequest build() {
            return new DeleteProtectionGroupRequest(this);
        } 

    } 

}
