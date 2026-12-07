// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link DeleteInvitationCodeRequest} extends {@link RequestModel}
 *
 * <p>DeleteInvitationCodeRequest</p>
 */
public class DeleteInvitationCodeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("InvitationCode")
    private String invitationCode;

    private DeleteInvitationCodeRequest(Builder builder) {
        super(builder);
        this.invitationCode = builder.invitationCode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteInvitationCodeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return invitationCode
     */
    public String getInvitationCode() {
        return this.invitationCode;
    }

    public static final class Builder extends Request.Builder<DeleteInvitationCodeRequest, Builder> {
        private String invitationCode; 

        private Builder() {
            super();
        } 

        private Builder(DeleteInvitationCodeRequest request) {
            super(request);
            this.invitationCode = request.invitationCode;
        } 

        /**
         * <p>The desktop client management invitation code to delete.</p>
         * 
         * <strong>example:</strong>
         * <p>000000</p>
         */
        public Builder invitationCode(String invitationCode) {
            this.putBodyParameter("InvitationCode", invitationCode);
            this.invitationCode = invitationCode;
            return this;
        }

        @Override
        public DeleteInvitationCodeRequest build() {
            return new DeleteInvitationCodeRequest(this);
        } 

    } 

}
