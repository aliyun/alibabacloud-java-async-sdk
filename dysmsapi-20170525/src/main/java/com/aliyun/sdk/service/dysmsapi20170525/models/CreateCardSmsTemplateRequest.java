// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link CreateCardSmsTemplateRequest} extends {@link RequestModel}
 *
 * <p>CreateCardSmsTemplateRequest</p>
 */
public class CreateCardSmsTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Factorys")
    private String factorys;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Memo")
    private String memo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Template")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> template;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateName;

    private CreateCardSmsTemplateRequest(Builder builder) {
        super(builder);
        this.factorys = builder.factorys;
        this.memo = builder.memo;
        this.template = builder.template;
        this.templateName = builder.templateName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateCardSmsTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return factorys
     */
    public String getFactorys() {
        return this.factorys;
    }

    /**
     * @return memo
     */
    public String getMemo() {
        return this.memo;
    }

    /**
     * @return template
     */
    public java.util.Map<String, ?> getTemplate() {
        return this.template;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    public static final class Builder extends Request.Builder<CreateCardSmsTemplateRequest, Builder> {
        private String factorys; 
        private String memo; 
        private java.util.Map<String, ?> template; 
        private String templateName; 

        private Builder() {
            super();
        } 

        private Builder(CreateCardSmsTemplateRequest request) {
            super(request);
            this.factorys = request.factorys;
            this.memo = request.memo;
            this.template = request.template;
            this.templateName = request.templateName;
        } 

        /**
         * <p>The manufacturers to which the template is submitted. Valid values:</p>
         * <ul>
         * <li><strong>HuaWei</strong>: Huawei.</li>
         * <li><strong>XiaoMi</strong>: Xiaomi.</li>
         * <li><strong>OPPO</strong>: OPPO.</li>
         * <li><strong>VIVO</strong>: VIVO.</li>
         * <li><strong>MEIZU</strong>: Meizu.</li>
         * <li><strong>HONOR</strong>: Honor.</li>
         * </ul>
         * <blockquote>
         * <p>If this parameter is not specified, the system automatically matches the mobile phone manufacturers that support the template.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;HuaWei&quot;,&quot;XiaoMi&quot;]</p>
         */
        public Builder factorys(String factorys) {
            this.putQueryParameter("Factorys", factorys);
            this.factorys = factorys;
            return this;
        }

        /**
         * <p>The description of the uploaded template.</p>
         * 
         * <strong>example:</strong>
         * <p>Image-text template.</p>
         */
        public Builder memo(String memo) {
            this.putQueryParameter("Memo", memo);
            this.memo = memo;
            return this;
        }

        /**
         * <p>The content of the card SMS template.</p>
         * <blockquote>
         * <ul>
         * <li>For descriptions of fields such as Template, ExtendInfo, TemplateContent, TmpCard, and Action, see <a href="https://help.aliyun.com/document_detail/434929.html">Card SMS template parameter field descriptions</a>.</li>
         * <li>The content structure varies depending on the type of card SMS template. For more information, see <a href="https://help.aliyun.com/document_detail/435361.html">Card SMS template examples</a>.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *        &quot;extendInfo&quot;:{
         *               &quot;scene&quot;:&quot;HMOVM image-text&quot;,
         *               &quot;purpose&quot;:&quot;2&quot;,
         *               &quot;userExt&quot;:{
         *                      &quot;outId&quot;:&quot;1234554321&quot;
         *               }
         *        },
         *        &quot;templateContent&quot;:{
         *               &quot;pages&quot;:[
         *                      {
         * &quot;tmpCards&quot;:[
         *                                    {
         *                                           &quot;type&quot;:&quot;IMAGE&quot;,
         *                                           &quot;srcType&quot;:1,
         *                                           &quot;src&quot;:&quot;28755&quot;,
         *                                           &quot;actionType&quot;:&quot;OPEN_APP&quot;,
         *                                           &quot;action&quot;:{
         *                                                  &quot;target&quot;:&quot;<a href="https://s.tb.cn/c.KxzZ">https://s.tb.cn/c.KxzZ</a>&quot;,
         *                                                  &quot;merchantName&quot;:&quot;Test-Image-text template&quot;,
         *                                                  &quot;packageName&quot;:[
         *                                                         &quot;com.taobao.taobao&quot;],
         *                                                  &quot;floorUrl&quot;:&quot;<a href="https://s.tb.cn/c.KxzZ">https://s.tb.cn/c.KxzZ</a>&quot;
         *                                           },
         *                                           &quot;positionNumber&quot;:1
         *                                    },
         *                                    {
         *                                           &quot;type&quot;:&quot;TEXT&quot;,
         *                                           &quot;content&quot;:&quot;Test- BENZ AMG 2020 Test Drive Invitation&quot;,
         *                                           &quot;isTextTitle&quot;:true,
         *                                           &quot;positionNumber&quot;:2
         *                                    },
         *                                    {
         *                                           &quot;type&quot;:&quot;TEXT&quot;,
         *                                           &quot;content&quot;:&quot;Test-Mercedes-Benz, innovation and passion never die. As an automobile XXXX&quot;,
         *                                           &quot;isTextTitle&quot;:false,
         *                                           &quot;positionNumber&quot;:3
         *                                    },
         *                                    {
         *                                           &quot;type&quot;:&quot;BUTTON&quot;,
         *                                           &quot;content&quot;:&quot;Book a test drive&quot;,
         *                                           &quot;actionType&quot;:&quot;OPEN_BROWSER&quot;,
         *                                           &quot;action&quot;:{
         *                                                  &quot;target&quot;:&quot;<a href="https://www.mercedes-benz.com.cn">https://www.mercedes-benz.com.cn</a>&quot;,
         *                                                  &quot;merchantName&quot;:&quot;Test-Redirecting to Mercedes-Benz&quot;
         * },
         *                                           &quot;positionNumber&quot;:4
         *                                    }]
         *                      }]
         *        },
         *        &quot;cardSignName&quot;:&quot;Alibaba Cloud&quot;,
         *        &quot;cardType&quot;:5,
         *        &quot;companyName&quot;: &quot;Company name&quot;
         * }</p>
         */
        public Builder template(java.util.Map<String, ?> template) {
            String templateShrink = shrink(template, "Template", "json");
            this.putQueryParameter("Template", templateShrink);
            this.template = template;
            return this;
        }

        /**
         * <p>The name of the card SMS template.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud image-text template.</p>
         */
        public Builder templateName(String templateName) {
            this.putQueryParameter("TemplateName", templateName);
            this.templateName = templateName;
            return this;
        }

        @Override
        public CreateCardSmsTemplateRequest build() {
            return new CreateCardSmsTemplateRequest(this);
        } 

    } 

}
