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
 * {@link ModifyP2pDesktopEgressModeRequest} extends {@link RequestModel}
 *
 * <p>ModifyP2pDesktopEgressModeRequest</p>
 */
public class ModifyP2pDesktopEgressModeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DesktopId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String desktopId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String egressMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    private ModifyP2pDesktopEgressModeRequest(Builder builder) {
        super(builder);
        this.desktopId = builder.desktopId;
        this.egressMode = builder.egressMode;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyP2pDesktopEgressModeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return desktopId
     */
    public String getDesktopId() {
        return this.desktopId;
    }

    /**
     * @return egressMode
     */
    public String getEgressMode() {
        return this.egressMode;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<ModifyP2pDesktopEgressModeRequest, Builder> {
        private String desktopId; 
        private String egressMode; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyP2pDesktopEgressModeRequest request) {
            super(request);
            this.desktopId = request.desktopId;
            this.egressMode = request.egressMode;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The instance ID of the cloud desktop.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ecd-7gghnwdsgst8ysg1m</p>
         */
        public Builder desktopId(String desktopId) {
            this.putBodyParameter("DesktopId", desktopId);
            this.desktopId = desktopId;
            return this;
        }

        /**
         * <p>The egress mode for a single P2P desktop. Valid values: DIRECT (direct cloud egress) and BACKFLOW (user backflow).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DIRECT</p>
         */
        public Builder egressMode(String egressMode) {
            this.putBodyParameter("EgressMode", egressMode);
            this.egressMode = egressMode;
            return this;
        }

        /**
         * <p>The region ID of the cloud desktop, such as cn-hangzhou.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public ModifyP2pDesktopEgressModeRequest build() {
            return new ModifyP2pDesktopEgressModeRequest(this);
        } 

    } 

}
