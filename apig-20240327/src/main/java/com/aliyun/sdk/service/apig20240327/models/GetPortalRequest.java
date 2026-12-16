// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.apig20240327.models;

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
 * {@link GetPortalRequest} extends {@link RequestModel}
 *
 * <p>GetPortalRequest</p>
 */
public class GetPortalRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("portalId")
    private String portalId;

    private GetPortalRequest(Builder builder) {
        super(builder);
        this.portalId = builder.portalId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPortalRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return portalId
     */
    public String getPortalId() {
        return this.portalId;
    }

    public static final class Builder extends Request.Builder<GetPortalRequest, Builder> {
        private String portalId; 

        private Builder() {
            super();
        } 

        private Builder(GetPortalRequest request) {
            super(request);
            this.portalId = request.portalId;
        } 

        /**
         * <p>The ID of the portal to query. You can obtain this ID from the portalId parameter in the CreatePortal response or the portalId parameter of an item in the ListPortals response. This ID shares the same /himarket/v1/portals/{portalId} path with GetPortal, UpdatePortal, and DeletePortal to locate the portal.</p>
         * 
         * <strong>example:</strong>
         * <p>portal-xxxxxxxx</p>
         */
        public Builder portalId(String portalId) {
            this.putPathParameter("portalId", portalId);
            this.portalId = portalId;
            return this;
        }

        @Override
        public GetPortalRequest build() {
            return new GetPortalRequest(this);
        } 

    } 

}
