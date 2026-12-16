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
 * {@link ModifyMonitorAccountsModeRequest} extends {@link RequestModel}
 *
 * <p>ModifyMonitorAccountsModeRequest</p>
 */
public class ModifyMonitorAccountsModeRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AccountIds")
    @com.aliyun.core.annotation.Validation(required = true)
    private String accountIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer mode;

    private ModifyMonitorAccountsModeRequest(Builder builder) {
        super(builder);
        this.accountIds = builder.accountIds;
        this.mode = builder.mode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyMonitorAccountsModeRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accountIds
     */
    public String getAccountIds() {
        return this.accountIds;
    }

    /**
     * @return mode
     */
    public Integer getMode() {
        return this.mode;
    }

    public static final class Builder extends Request.Builder<ModifyMonitorAccountsModeRequest, Builder> {
        private String accountIds; 
        private Integer mode; 

        private Builder() {
            super();
        } 

        private Builder(ModifyMonitorAccountsModeRequest request) {
            super(request);
            this.accountIds = request.accountIds;
            this.mode = request.mode;
        } 

        /**
         * <p>The list of IDs of member accounts (Alibaba Cloud account UIDs) for which to modify the policy pattern. Separate multiple IDs with commas. This parameter is required. If this parameter is empty, IllegalAccountIds is returned. The accounts must be managed. Otherwise, AccountIdNotInResourceDirectory is returned. You can call the ListAccountsInResourceDirectory operation to obtain the IDs of member accounts.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1026780160******,1457515594******</p>
         */
        public Builder accountIds(String accountIds) {
            this.putQueryParameter("AccountIds", accountIds);
            this.accountIds = accountIds;
            return this;
        }

        /**
         * <p>The policy mode. This parameter is required. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: CUSTOM (custom mode).</li>
         * <li><strong>1</strong>: INHERITED (inherited mode).
         * If you specify other values, IllegalAccountMode is returned. The default value for newly managed accounts is 0 (custom). The mode values are saved in batches by account and returned by query operations.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder mode(Integer mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        @Override
        public ModifyMonitorAccountsModeRequest build() {
            return new ModifyMonitorAccountsModeRequest(this);
        } 

    } 

}
