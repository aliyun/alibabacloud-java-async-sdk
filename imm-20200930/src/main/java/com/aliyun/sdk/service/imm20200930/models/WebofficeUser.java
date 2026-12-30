// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.imm20200930.models;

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
 * {@link WebofficeUser} extends {@link TeaModel}
 *
 * <p>WebofficeUser</p>
 */
public class WebofficeUser extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Avatar")
    private String avatar;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("Name")
    private String name;

    private WebofficeUser(Builder builder) {
        this.avatar = builder.avatar;
        this.id = builder.id;
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WebofficeUser create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return avatar
     */
    public String getAvatar() {
        return this.avatar;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder {
        private String avatar; 
        private String id; 
        private String name; 

        private Builder() {
        } 

        private Builder(WebofficeUser model) {
            this.avatar = model.avatar;
            this.id = model.id;
            this.name = model.name;
        } 

        /**
         * <p>The URL of the profile picture. This field is customizable. You can specify a business-related profile picture URL. The user information is displayed on the WebOffice page.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://example.com/?id=user1">http://example.com/?id=user1</a></p>
         */
        public Builder avatar(String avatar) {
            this.avatar = avatar;
            return this;
        }

        /**
         * <p>The user ID. This field is customizable. You can specify a business-related user ID. The user information is displayed on the WebOffice page. The value consists of letters and digits and cannot exceed 15 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>user1</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The username. This field is customizable. You can specify a business-related username. The user information is displayed on the WebOffice page. The naming rules are as follows:</p>
         * <ul>
         * <li><p>The value can contain only digits, uppercase and lowercase letters, hyphens (-), underscores (_), plus signs (+), forward slashes (/), equal signs (=), and at signs (@).</p>
         * </li>
         * <li><p>The value cannot exceed 32 characters in length.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>test-user1</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        public WebofficeUser build() {
            return new WebofficeUser(this);
        } 

    } 

}
