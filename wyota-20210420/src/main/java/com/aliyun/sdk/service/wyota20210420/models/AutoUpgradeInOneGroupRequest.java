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
 * {@link AutoUpgradeInOneGroupRequest} extends {@link RequestModel}
 *
 * <p>AutoUpgradeInOneGroupRequest</p>
 */
public class AutoUpgradeInOneGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TerminalGroupId")
    private String terminalGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("WakeUpByAgw")
    private Boolean wakeUpByAgw;

    private AutoUpgradeInOneGroupRequest(Builder builder) {
        super(builder);
        this.mainBizType = builder.mainBizType;
        this.terminalGroupId = builder.terminalGroupId;
        this.wakeUpByAgw = builder.wakeUpByAgw;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AutoUpgradeInOneGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    /**
     * @return terminalGroupId
     */
    public String getTerminalGroupId() {
        return this.terminalGroupId;
    }

    /**
     * @return wakeUpByAgw
     */
    public Boolean getWakeUpByAgw() {
        return this.wakeUpByAgw;
    }

    public static final class Builder extends Request.Builder<AutoUpgradeInOneGroupRequest, Builder> {
        private String mainBizType; 
        private String terminalGroupId; 
        private Boolean wakeUpByAgw; 

        private Builder() {
            super();
        } 

        private Builder(AutoUpgradeInOneGroupRequest request) {
            super(request);
            this.mainBizType = request.mainBizType;
            this.terminalGroupId = request.terminalGroupId;
            this.wakeUpByAgw = request.wakeUpByAgw;
        } 

        /**
         * <p>The main business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        /**
         * <p>The ID of the group.</p>
         * 
         * <strong>example:</strong>
         * <p>tg-example</p>
         */
        public Builder terminalGroupId(String terminalGroupId) {
            this.putBodyParameter("TerminalGroupId", terminalGroupId);
            this.terminalGroupId = terminalGroupId;
            return this;
        }

        /**
         * <p>Specifies whether to wake up terminals by using the Wuying gateway.</p>
         */
        public Builder wakeUpByAgw(Boolean wakeUpByAgw) {
            this.putBodyParameter("WakeUpByAgw", wakeUpByAgw);
            this.wakeUpByAgw = wakeUpByAgw;
            return this;
        }

        @Override
        public AutoUpgradeInOneGroupRequest build() {
            return new AutoUpgradeInOneGroupRequest(this);
        } 

    } 

}
