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
 * {@link ChangeUserLangRequest} extends {@link RequestModel}
 *
 * <p>ChangeUserLangRequest</p>
 */
public class ChangeUserLangRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserLang")
    private String userLang;

    private ChangeUserLangRequest(Builder builder) {
        super(builder);
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.userLang = builder.userLang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ChangeUserLangRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return userLang
     */
    public String getUserLang() {
        return this.userLang;
    }

    public static final class Builder extends Request.Builder<ChangeUserLangRequest, Builder> {
        private Long resourceDirectoryAccountId; 
        private String userLang; 

        private Builder() {
            super();
        } 

        private Builder(ChangeUserLangRequest request) {
            super(request);
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.userLang = request.userLang;
        } 

        /**
         * <p>The ID of the member accounts in the resource folder, which is an Alibaba Cloud account.</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to retrieve this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>Sets the language. Valid values:</p>
         * <ul>
         * <li>zh: Chinese</li>
         * <li>en: English</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder userLang(String userLang) {
            this.putQueryParameter("UserLang", userLang);
            this.userLang = userLang;
            return this;
        }

        @Override
        public ChangeUserLangRequest build() {
            return new ChangeUserLangRequest(this);
        } 

    } 

}
