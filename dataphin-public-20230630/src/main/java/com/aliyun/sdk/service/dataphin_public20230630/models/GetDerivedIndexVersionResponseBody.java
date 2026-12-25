// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dataphin_public20230630.models;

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
 * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
 *
 * <p>GetDerivedIndexVersionResponseBody</p>
 */
public class GetDerivedIndexVersionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetDerivedIndexVersionResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetDerivedIndexVersionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetDerivedIndexVersionResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code. A value of OK indicates that the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The snapshot and version information of the derived metric for a specified version. For the version number, see VersionDTO.Version.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>75DD06F8-1661-5A6E-B0A6-7E23133BDC60</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetDerivedIndexVersionResponseBody build() {
            return new GetDerivedIndexVersionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class CatalogDTOS extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private CatalogDTOS(Builder builder) {
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CatalogDTOS create() {
            return builder().build();
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String bizOwner; 
            private String bizOwnerName; 
            private Long bizUnitId; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(CatalogDTOS model) {
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The user ID of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the metric catalog displayed in the console. For the English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>支付</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The user ID of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the metric catalog. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment instructions</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The unique identifier of the metric catalog within its scope.</p>
             * 
             * <strong>example:</strong>
             * <p>620</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user ID of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the metric catalog. To display the Chinese name, read Cn.</p>
             * 
             * <strong>example:</strong>
             * <p>payment</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public CatalogDTOS build() {
                return new CatalogDTOS(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class DataDomain extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Abbreviation")
        private String abbreviation;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("FullCn")
        private String fullCn;

        @com.aliyun.core.annotation.NameInMap("FullName")
        private String fullName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("ParentDataDomainId")
        private Long parentDataDomainId;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private DataDomain(Builder builder) {
            this.abbreviation = builder.abbreviation;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitId = builder.bizUnitId;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.fullCn = builder.fullCn;
            this.fullName = builder.fullName;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.parentDataDomainId = builder.parentDataDomainId;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDomain create() {
            return builder().build();
        }

        /**
         * @return abbreviation
         */
        public String getAbbreviation() {
            return this.abbreviation;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return fullCn
         */
        public String getFullCn() {
            return this.fullCn;
        }

        /**
         * @return fullName
         */
        public String getFullName() {
            return this.fullName;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return parentDataDomainId
         */
        public Long getParentDataDomainId() {
            return this.parentDataDomainId;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String abbreviation; 
            private String bizOwner; 
            private String bizOwnerName; 
            private Long bizUnitId; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private String fullCn; 
            private String fullName; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Long parentDataDomainId; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(DataDomain model) {
                this.abbreviation = model.abbreviation;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitId = model.bizUnitId;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.fullCn = model.fullCn;
                this.fullName = model.fullName;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.parentDataDomainId = model.parentDataDomainId;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The English abbreviation configured for the data domain. You can use it to identify the data domain part in the naming.</p>
             * 
             * <strong>example:</strong>
             * <p>trd</p>
             */
            public Builder abbreviation(String abbreviation) {
                this.abbreviation = abbreviation;
                return this;
            }

            /**
             * <p>The user ID of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The Chinese name of the data domain displayed in the user interface. For the corresponding English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>交易</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The user ID of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the data domain. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Transaction description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The Chinese path containing the names of parent data domains.</p>
             * 
             * <strong>example:</strong>
             * <p>交易/支付</p>
             */
            public Builder fullCn(String fullCn) {
                this.fullCn = fullCn;
                return this;
            }

            /**
             * <p>The English path containing the names of parent data domains.</p>
             * 
             * <strong>example:</strong>
             * <p>trade/payment</p>
             */
            public Builder fullName(String fullName) {
                this.fullName = fullName;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The unique identifier of the data domain within its scope.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user ID of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The English name of the data domain. To display the Chinese name, read the Cn field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0a</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The ID of the direct parent data domain used to build the data domain hierarchy. Top-level data domains may not have a parent.</p>
             * 
             * <strong>example:</strong>
             * <p>102</p>
             */
            public Builder parentDataDomainId(Long parentDataDomainId) {
                this.parentDataDomainId = parentDataDomainId;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public DataDomain build() {
                return new DataDomain(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class DimPaths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DimCn")
        private String dimCn;

        @com.aliyun.core.annotation.NameInMap("DimId")
        private Long dimId;

        @com.aliyun.core.annotation.NameInMap("DimName")
        private String dimName;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("RoleForIndex")
        private String roleForIndex;

        private DimPaths(Builder builder) {
            this.dimCn = builder.dimCn;
            this.dimId = builder.dimId;
            this.dimName = builder.dimName;
            this.path = builder.path;
            this.roleForIndex = builder.roleForIndex;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DimPaths create() {
            return builder().build();
        }

        /**
         * @return dimCn
         */
        public String getDimCn() {
            return this.dimCn;
        }

        /**
         * @return dimId
         */
        public Long getDimId() {
            return this.dimId;
        }

        /**
         * @return dimName
         */
        public String getDimName() {
            return this.dimName;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return roleForIndex
         */
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

        public static final class Builder {
            private String dimCn; 
            private Long dimId; 
            private String dimName; 
            private String path; 
            private String roleForIndex; 

            private Builder() {
            } 

            private Builder(DimPaths model) {
                this.dimCn = model.dimCn;
                this.dimId = model.dimId;
                this.dimName = model.dimName;
                this.path = model.path;
                this.roleForIndex = model.roleForIndex;
            } 

            /**
             * <p>The display name of the destination dimension for the current statistical path.</p>
             * 
             * <strong>example:</strong>
             * <p>买家维度</p>
             */
            public Builder dimCn(String dimCn) {
                this.dimCn = dimCn;
                return this;
            }

            /**
             * <p>The identifier of the dimension table associated with the path. Use this value as the ModelId parameter when calling GetDimTable.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimId(Long dimId) {
                this.dimId = dimId;
                return this;
            }

            /**
             * <p>The name of the dimension to which the current statistical path points.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder dimName(String dimName) {
                this.dimName = dimName;
                return this;
            }

            /**
             * <p>The path from the source table to the destination dimension. When creating a metric, use the actual available paths returned by GetDerivedIndexOptions.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The role used to distinguish multiple references to the same dimension within the same granularity. This parameter is required when the same dimension is referenced multiple times. Leave it empty in other scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>buyer</p>
             */
            public Builder roleForIndex(String roleForIndex) {
                this.roleForIndex = roleForIndex;
                return this;
            }

            public DimPaths build() {
                return new DimPaths(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class ParentAtomicIndex extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        private Long atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private Long bizConditionId;

        @com.aliyun.core.annotation.NameInMap("DimPaths")
        private java.util.List<DimPaths> dimPaths;

        private ParentAtomicIndex(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.bizConditionId = builder.bizConditionId;
            this.dimPaths = builder.dimPaths;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ParentAtomicIndex create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        /**
         * @return bizConditionId
         */
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        /**
         * @return dimPaths
         */
        public java.util.List<DimPaths> getDimPaths() {
            return this.dimPaths;
        }

        public static final class Builder {
            private Long atomicIndexId; 
            private Long bizConditionId; 
            private java.util.List<DimPaths> dimPaths; 

            private Builder() {
            } 

            private Builder(ParentAtomicIndex model) {
                this.atomicIndexId = model.atomicIndexId;
                this.bizConditionId = model.bizConditionId;
                this.dimPaths = model.dimPaths;
            } 

            /**
             * <p>The atomic metric that serves as the calculation basis for the derived metric. Use this value to call GetAtomicIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>The business filter associated with the current logic. Pass this value to the Id parameter of GetBizCondition when querying business filters.</p>
             * 
             * <strong>example:</strong>
             * <p>223535</p>
             */
            public Builder bizConditionId(Long bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            /**
             * <p>The statistical paths from the current parent metric to each dimension. Roles are required to distinguish references only when the same dimension appears multiple times in the granularity.</p>
             */
            public Builder dimPaths(java.util.List<DimPaths> dimPaths) {
                this.dimPaths = dimPaths;
                return this;
            }

            public ParentAtomicIndex build() {
                return new ParentAtomicIndex(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class ParentAtomicIndexesDimPaths extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DimCn")
        private String dimCn;

        @com.aliyun.core.annotation.NameInMap("DimId")
        private Long dimId;

        @com.aliyun.core.annotation.NameInMap("DimName")
        private String dimName;

        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("RoleForIndex")
        private String roleForIndex;

        private ParentAtomicIndexesDimPaths(Builder builder) {
            this.dimCn = builder.dimCn;
            this.dimId = builder.dimId;
            this.dimName = builder.dimName;
            this.path = builder.path;
            this.roleForIndex = builder.roleForIndex;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ParentAtomicIndexesDimPaths create() {
            return builder().build();
        }

        /**
         * @return dimCn
         */
        public String getDimCn() {
            return this.dimCn;
        }

        /**
         * @return dimId
         */
        public Long getDimId() {
            return this.dimId;
        }

        /**
         * @return dimName
         */
        public String getDimName() {
            return this.dimName;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return roleForIndex
         */
        public String getRoleForIndex() {
            return this.roleForIndex;
        }

        public static final class Builder {
            private String dimCn; 
            private Long dimId; 
            private String dimName; 
            private String path; 
            private String roleForIndex; 

            private Builder() {
            } 

            private Builder(ParentAtomicIndexesDimPaths model) {
                this.dimCn = model.dimCn;
                this.dimId = model.dimId;
                this.dimName = model.dimName;
                this.path = model.path;
                this.roleForIndex = model.roleForIndex;
            } 

            /**
             * <p>The display name of the destination dimension for the current statistical path.</p>
             * 
             * <strong>example:</strong>
             * <p>买家维度</p>
             */
            public Builder dimCn(String dimCn) {
                this.dimCn = dimCn;
                return this;
            }

            /**
             * <p>The identifier of the dimension table associated with the path. Use this value as the ModelId parameter when calling GetDimTable.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimId(Long dimId) {
                this.dimId = dimId;
                return this;
            }

            /**
             * <p>The name of the dimension to which the current statistical path points.</p>
             * 
             * <strong>example:</strong>
             * <p>dim_c21c3ac0an</p>
             */
            public Builder dimName(String dimName) {
                this.dimName = dimName;
                return this;
            }

            /**
             * <p>The path from the source table to the destination dimension. When creating a metric, use the actual available paths returned by GetDerivedIndexOptions.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The role used to distinguish multiple references to the same dimension within the same granularity. This parameter is required when the same dimension is referenced multiple times. Leave it empty in other scenarios.</p>
             * 
             * <strong>example:</strong>
             * <p>buyer</p>
             */
            public Builder roleForIndex(String roleForIndex) {
                this.roleForIndex = roleForIndex;
                return this;
            }

            public ParentAtomicIndexesDimPaths build() {
                return new ParentAtomicIndexesDimPaths(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class ParentAtomicIndexes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomicIndexId")
        private Long atomicIndexId;

        @com.aliyun.core.annotation.NameInMap("BizConditionId")
        private Long bizConditionId;

        @com.aliyun.core.annotation.NameInMap("DimPaths")
        private java.util.List<ParentAtomicIndexesDimPaths> dimPaths;

        private ParentAtomicIndexes(Builder builder) {
            this.atomicIndexId = builder.atomicIndexId;
            this.bizConditionId = builder.bizConditionId;
            this.dimPaths = builder.dimPaths;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ParentAtomicIndexes create() {
            return builder().build();
        }

        /**
         * @return atomicIndexId
         */
        public Long getAtomicIndexId() {
            return this.atomicIndexId;
        }

        /**
         * @return bizConditionId
         */
        public Long getBizConditionId() {
            return this.bizConditionId;
        }

        /**
         * @return dimPaths
         */
        public java.util.List<ParentAtomicIndexesDimPaths> getDimPaths() {
            return this.dimPaths;
        }

        public static final class Builder {
            private Long atomicIndexId; 
            private Long bizConditionId; 
            private java.util.List<ParentAtomicIndexesDimPaths> dimPaths; 

            private Builder() {
            } 

            private Builder(ParentAtomicIndexes model) {
                this.atomicIndexId = model.atomicIndexId;
                this.bizConditionId = model.bizConditionId;
                this.dimPaths = model.dimPaths;
            } 

            /**
             * <p>The atomic metric that serves as the calculation basis for the derived metric. Use this value to call GetAtomicIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomicIndexId(Long atomicIndexId) {
                this.atomicIndexId = atomicIndexId;
                return this;
            }

            /**
             * <p>The business filter associated with the current logic. Pass this value to the Id parameter of GetBizCondition when querying business filters.</p>
             * 
             * <strong>example:</strong>
             * <p>223535</p>
             */
            public Builder bizConditionId(Long bizConditionId) {
                this.bizConditionId = bizConditionId;
                return this;
            }

            /**
             * <p>The statistical paths from the current parent metric to each dimension. Roles are required to distinguish references only when the same dimension appears multiple times in the granularity.</p>
             */
            public Builder dimPaths(java.util.List<ParentAtomicIndexesDimPaths> dimPaths) {
                this.dimPaths = dimPaths;
                return this;
            }

            public ParentAtomicIndexes build() {
                return new ParentAtomicIndexes(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class Partitions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttributeId")
        private Long attributeId;

        @com.aliyun.core.annotation.NameInMap("PartitionCn")
        private String partitionCn;

        @com.aliyun.core.annotation.NameInMap("PartitionColumnDataType")
        private String partitionColumnDataType;

        @com.aliyun.core.annotation.NameInMap("PartitionColumnDesc")
        private String partitionColumnDesc;

        @com.aliyun.core.annotation.NameInMap("PartitionColumnName")
        private String partitionColumnName;

        @com.aliyun.core.annotation.NameInMap("PartitionDataType")
        private String partitionDataType;

        @com.aliyun.core.annotation.NameInMap("PartitionFormat")
        private String partitionFormat;

        @com.aliyun.core.annotation.NameInMap("PartitionName")
        private String partitionName;

        @com.aliyun.core.annotation.NameInMap("PartitionType")
        private Integer partitionType;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumnExist")
        private Boolean physicalColumnExist;

        private Partitions(Builder builder) {
            this.attributeId = builder.attributeId;
            this.partitionCn = builder.partitionCn;
            this.partitionColumnDataType = builder.partitionColumnDataType;
            this.partitionColumnDesc = builder.partitionColumnDesc;
            this.partitionColumnName = builder.partitionColumnName;
            this.partitionDataType = builder.partitionDataType;
            this.partitionFormat = builder.partitionFormat;
            this.partitionName = builder.partitionName;
            this.partitionType = builder.partitionType;
            this.physicalColumnExist = builder.physicalColumnExist;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Partitions create() {
            return builder().build();
        }

        /**
         * @return attributeId
         */
        public Long getAttributeId() {
            return this.attributeId;
        }

        /**
         * @return partitionCn
         */
        public String getPartitionCn() {
            return this.partitionCn;
        }

        /**
         * @return partitionColumnDataType
         */
        public String getPartitionColumnDataType() {
            return this.partitionColumnDataType;
        }

        /**
         * @return partitionColumnDesc
         */
        public String getPartitionColumnDesc() {
            return this.partitionColumnDesc;
        }

        /**
         * @return partitionColumnName
         */
        public String getPartitionColumnName() {
            return this.partitionColumnName;
        }

        /**
         * @return partitionDataType
         */
        public String getPartitionDataType() {
            return this.partitionDataType;
        }

        /**
         * @return partitionFormat
         */
        public String getPartitionFormat() {
            return this.partitionFormat;
        }

        /**
         * @return partitionName
         */
        public String getPartitionName() {
            return this.partitionName;
        }

        /**
         * @return partitionType
         */
        public Integer getPartitionType() {
            return this.partitionType;
        }

        /**
         * @return physicalColumnExist
         */
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

        public static final class Builder {
            private Long attributeId; 
            private String partitionCn; 
            private String partitionColumnDataType; 
            private String partitionColumnDesc; 
            private String partitionColumnName; 
            private String partitionDataType; 
            private String partitionFormat; 
            private String partitionName; 
            private Integer partitionType; 
            private Boolean physicalColumnExist; 

            private Builder() {
            } 

            private Builder(Partitions model) {
                this.attributeId = model.attributeId;
                this.partitionCn = model.partitionCn;
                this.partitionColumnDataType = model.partitionColumnDataType;
                this.partitionColumnDesc = model.partitionColumnDesc;
                this.partitionColumnName = model.partitionColumnName;
                this.partitionDataType = model.partitionDataType;
                this.partitionFormat = model.partitionFormat;
                this.partitionName = model.partitionName;
                this.partitionType = model.partitionType;
                this.physicalColumnExist = model.physicalColumnExist;
            } 

            /**
             * <p>The identifier of the partition field in the corresponding materialized field or aggregate table attribute.</p>
             * 
             * <strong>example:</strong>
             * <p>223398</p>
             */
            public Builder attributeId(Long attributeId) {
                this.attributeId = attributeId;
                return this;
            }

            /**
             * <p>The display name that describes the meaning of the logical partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>业务日期</p>
             */
            public Builder partitionCn(String partitionCn) {
                this.partitionCn = partitionCn;
                return this;
            }

            /**
             * <p>The data type of the partition column in the corresponding physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>STRING</p>
             */
            public Builder partitionColumnDataType(String partitionColumnDataType) {
                this.partitionColumnDataType = partitionColumnDataType;
                return this;
            }

            /**
             * <p>The description of the partition column recorded in the physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>Statistical date</p>
             */
            public Builder partitionColumnDesc(String partitionColumnDesc) {
                this.partitionColumnDesc = partitionColumnDesc;
                return this;
            }

            /**
             * <p>The column name used when the logical partition is mapped to the physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>ds</p>
             */
            public Builder partitionColumnName(String partitionColumnName) {
                this.partitionColumnName = partitionColumnName;
                return this;
            }

            /**
             * <p>The data type of the logical partition field.</p>
             * 
             * <strong>example:</strong>
             * <p>STRING</p>
             */
            public Builder partitionDataType(String partitionDataType) {
                this.partitionDataType = partitionDataType;
                return this;
            }

            /**
             * <p>The format used to generate or parse partition values, such as yyyyMMdd for daily partitions.</p>
             * 
             * <strong>example:</strong>
             * <p>yyyyMMdd</p>
             */
            public Builder partitionFormat(String partitionFormat) {
                this.partitionFormat = partitionFormat;
                return this;
            }

            /**
             * <p>The name that identifies the partition in the logical model.</p>
             * 
             * <strong>example:</strong>
             * <p>ds</p>
             */
            public Builder partitionName(String partitionName) {
                this.partitionName = partitionName;
                return this;
            }

            /**
             * <p>Applies only to time partitions. Valid values: 1: Daily partition. 2: Hourly partition. 3: Minute partition.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder partitionType(Integer partitionType) {
                this.partitionType = partitionType;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. Indicates whether the mapped column exists in the corresponding physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder physicalColumnExist(Boolean physicalColumnExist) {
                this.physicalColumnExist = physicalColumnExist;
                return this;
            }

            public Partitions build() {
                return new Partitions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class PathList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AtomIndexId")
        private Long atomIndexId;

        @com.aliyun.core.annotation.NameInMap("BizObjectCn")
        private String bizObjectCn;

        @com.aliyun.core.annotation.NameInMap("BizObjectName")
        private String bizObjectName;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DerivedIndexId")
        private Long derivedIndexId;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("DimensionId")
        private Long dimensionId;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("RoleCn")
        private String roleCn;

        @com.aliyun.core.annotation.NameInMap("RoleName")
        private String roleName;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private PathList(Builder builder) {
            this.atomIndexId = builder.atomIndexId;
            this.bizObjectCn = builder.bizObjectCn;
            this.bizObjectName = builder.bizObjectName;
            this.bizOwner = builder.bizOwner;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.derivedIndexId = builder.derivedIndexId;
            this.des = builder.des;
            this.dimensionId = builder.dimensionId;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.owner = builder.owner;
            this.roleCn = builder.roleCn;
            this.roleName = builder.roleName;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PathList create() {
            return builder().build();
        }

        /**
         * @return atomIndexId
         */
        public Long getAtomIndexId() {
            return this.atomIndexId;
        }

        /**
         * @return bizObjectCn
         */
        public String getBizObjectCn() {
            return this.bizObjectCn;
        }

        /**
         * @return bizObjectName
         */
        public String getBizObjectName() {
            return this.bizObjectName;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return derivedIndexId
         */
        public Long getDerivedIndexId() {
            return this.derivedIndexId;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return dimensionId
         */
        public Long getDimensionId() {
            return this.dimensionId;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return roleCn
         */
        public String getRoleCn() {
            return this.roleCn;
        }

        /**
         * @return roleName
         */
        public String getRoleName() {
            return this.roleName;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private Long atomIndexId; 
            private String bizObjectCn; 
            private String bizObjectName; 
            private String bizOwner; 
            private String cn; 
            private String dataOwner; 
            private Long derivedIndexId; 
            private String des; 
            private Long dimensionId; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String name; 
            private String opsOwner; 
            private String owner; 
            private String roleCn; 
            private String roleName; 
            private Integer status; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(PathList model) {
                this.atomIndexId = model.atomIndexId;
                this.bizObjectCn = model.bizObjectCn;
                this.bizObjectName = model.bizObjectName;
                this.bizOwner = model.bizOwner;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.derivedIndexId = model.derivedIndexId;
                this.des = model.des;
                this.dimensionId = model.dimensionId;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.owner = model.owner;
                this.roleCn = model.roleCn;
                this.roleName = model.roleName;
                this.status = model.status;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The identifier of the associated atomic metric, which can be passed to the Id parameter of GetAtomicIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223528</p>
             */
            public Builder atomIndexId(Long atomIndexId) {
                this.atomIndexId = atomIndexId;
                return this;
            }

            /**
             * <p>The display name of the business object associated with the path.</p>
             * 
             * <strong>example:</strong>
             * <p>客户</p>
             */
            public Builder bizObjectCn(String bizObjectCn) {
                this.bizObjectCn = bizObjectCn;
                return this;
            }

            /**
             * <p>The English name of the business object associated with the path.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder bizObjectName(String bizObjectName) {
                this.bizObjectName = bizObjectName;
                return this;
            }

            /**
             * <p>The user ID of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The Chinese name used to display the statistical path in the user interface. For the corresponding English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>支付到客户</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The user ID of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The identifier of the derived metric to which the path belongs, which can be used as the Id parameter for GetDerivedIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223556</p>
             */
            public Builder derivedIndexId(Long derivedIndexId) {
                this.derivedIndexId = derivedIndexId;
                return this;
            }

            /**
             * <p>Records the business meaning or usage instructions of the statistical path. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment to customer description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The identifier of the associated dimension, which can be used to locate the corresponding dimension table.</p>
             * 
             * <strong>example:</strong>
             * <p>223396</p>
             */
            public Builder dimensionId(Long dimensionId) {
                this.dimensionId = dimensionId;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The unique identifier of the statistical path within its scope.</p>
             * 
             * <strong>example:</strong>
             * <p>621</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user ID of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The name of the current statistical path, including the source and the traversed dimensions.</p>
             * 
             * <strong>example:</strong>
             * <p>fct_c21c3ac0af.dim_c21c3ac0an</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The Chinese name used to display the business role played by the dimension in the path.</p>
             * 
             * <strong>example:</strong>
             * <p>买家</p>
             */
            public Builder roleCn(String roleCn) {
                this.roleCn = roleCn;
                return this;
            }

            /**
             * <p>Identifies the purpose of the dimension in this relationship, such as buyer or seller.</p>
             * 
             * <strong>example:</strong>
             * <p>buyer</p>
             */
            public Builder roleName(String roleName) {
                this.roleName = roleName;
                return this;
            }

            /**
             * <p>The development status. Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: In development. A submitted item in the development environment must still be published separately to the production environment.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public PathList build() {
                return new PathList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class Project extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("BizUnitCn")
        private String bizUnitCn;

        @com.aliyun.core.annotation.NameInMap("BizUnitId")
        private Long bizUnitId;

        @com.aliyun.core.annotation.NameInMap("BizUnitName")
        private String bizUnitName;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("DataSourceId")
        private Long dataSourceId;

        @com.aliyun.core.annotation.NameInMap("DataSourceName")
        private String dataSourceName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("Env")
        private String env;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("IsShareComputerProject")
        private Boolean isShareComputerProject;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("ModeEnum")
        private String modeEnum;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NameSpaceTag")
        private String nameSpaceTag;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private Project(Builder builder) {
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.bizUnitCn = builder.bizUnitCn;
            this.bizUnitId = builder.bizUnitId;
            this.bizUnitName = builder.bizUnitName;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.dataSourceId = builder.dataSourceId;
            this.dataSourceName = builder.dataSourceName;
            this.des = builder.des;
            this.env = builder.env;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.isShareComputerProject = builder.isShareComputerProject;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.modeEnum = builder.modeEnum;
            this.name = builder.name;
            this.nameSpaceTag = builder.nameSpaceTag;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Project create() {
            return builder().build();
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return bizUnitCn
         */
        public String getBizUnitCn() {
            return this.bizUnitCn;
        }

        /**
         * @return bizUnitId
         */
        public Long getBizUnitId() {
            return this.bizUnitId;
        }

        /**
         * @return bizUnitName
         */
        public String getBizUnitName() {
            return this.bizUnitName;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return dataSourceId
         */
        public Long getDataSourceId() {
            return this.dataSourceId;
        }

        /**
         * @return dataSourceName
         */
        public String getDataSourceName() {
            return this.dataSourceName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return env
         */
        public String getEnv() {
            return this.env;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return isShareComputerProject
         */
        public Boolean getIsShareComputerProject() {
            return this.isShareComputerProject;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return modeEnum
         */
        public String getModeEnum() {
            return this.modeEnum;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nameSpaceTag
         */
        public String getNameSpaceTag() {
            return this.nameSpaceTag;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String bizOwner; 
            private String bizOwnerName; 
            private String bizUnitCn; 
            private Long bizUnitId; 
            private String bizUnitName; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private Long dataSourceId; 
            private String dataSourceName; 
            private String des; 
            private String env; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private Boolean isShareComputerProject; 
            private String lastModifier; 
            private String lastModifierName; 
            private String modeEnum; 
            private String name; 
            private String nameSpaceTag; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(Project model) {
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.bizUnitCn = model.bizUnitCn;
                this.bizUnitId = model.bizUnitId;
                this.bizUnitName = model.bizUnitName;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.dataSourceId = model.dataSourceId;
                this.dataSourceName = model.dataSourceName;
                this.des = model.des;
                this.env = model.env;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.isShareComputerProject = model.isShareComputerProject;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.modeEnum = model.modeEnum;
                this.name = model.name;
                this.nameSpaceTag = model.nameSpaceTag;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The user ID of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The Chinese name of the business unit used for display purposes. Use BizUnitId for queries.</p>
             * 
             * <strong>example:</strong>
             * <p>交易</p>
             */
            public Builder bizUnitCn(String bizUnitCn) {
                this.bizUnitCn = bizUnitCn;
                return this;
            }

            /**
             * <p>The ID of the business unit to which the record belongs. You can use this ID to limit the scope of list queries.</p>
             * 
             * <strong>example:</strong>
             * <p>7306990012783552</p>
             */
            public Builder bizUnitId(Long bizUnitId) {
                this.bizUnitId = bizUnitId;
                return this;
            }

            /**
             * <p>The English name of the business unit to which the object belongs. This may differ from the project name.</p>
             * 
             * <strong>example:</strong>
             * <p>trade</p>
             */
            public Builder bizUnitName(String bizUnitName) {
                this.bizUnitName = bizUnitName;
                return this;
            }

            /**
             * <p>The Chinese name of the project used for display in the console. For the corresponding English name, refer to Name.</p>
             * 
             * <strong>example:</strong>
             * <p>开发项目</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The user ID of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The identifier of the data source used by the project.</p>
             * 
             * <strong>example:</strong>
             * <p>3010</p>
             */
            public Builder dataSourceId(Long dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * <p>The name of the data source associated with the project.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_dev</p>
             */
            public Builder dataSourceName(String dataSourceName) {
                this.dataSourceName = dataSourceName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the project. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Development project description</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The project environment. Valid values: DEV: Development environment. PROD: Production environment or basic project.</p>
             * 
             * <strong>example:</strong>
             * <p>DEV</p>
             */
            public Builder env(String env) {
                this.env = env;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The ID of the project to which the derived metric belongs. Pass this value to ProjectId when calling GetDerivedIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>7308813864180736</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>Specifies whether the project is a shared computing project. A value of true indicates that the current project uses the shared computing project configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isShareComputerProject(Boolean isShareComputerProject) {
                this.isShareComputerProject = isShareComputerProject;
                return this;
            }

            /**
             * <p>The user ID of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The project mode. A value of BASIC indicates a basic project. A value of DEV_PROD indicates a project with isolated development and production environments.</p>
             * 
             * <strong>example:</strong>
             * <p>DEV_PROD</p>
             */
            public Builder modeEnum(String modeEnum) {
                this.modeEnum = modeEnum;
                return this;
            }

            /**
             * <p>The English name of the project. To display the Chinese name, refer to Cn.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project_dev</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The tag used to identify the namespace of the project.</p>
             * 
             * <strong>example:</strong>
             * <p>dev</p>
             */
            public Builder nameSpaceTag(String nameSpaceTag) {
                this.nameSpaceTag = nameSpaceTag;
                return this;
            }

            /**
             * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public Project build() {
                return new Project(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class StatPeriod extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Abbreviation")
        private String abbreviation;

        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("EndTime")
        private String endTime;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("LogicSwitch")
        private Boolean logicSwitch;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("PeriodEnd")
        private String periodEnd;

        @com.aliyun.core.annotation.NameInMap("PeriodStart")
        private String periodStart;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private Integer periodType;

        @com.aliyun.core.annotation.NameInMap("StartTime")
        private String startTime;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        private StatPeriod(Builder builder) {
            this.abbreviation = builder.abbreviation;
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.cn = builder.cn;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.des = builder.des;
            this.endTime = builder.endTime;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.logicSwitch = builder.logicSwitch;
            this.name = builder.name;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.periodEnd = builder.periodEnd;
            this.periodStart = builder.periodStart;
            this.periodType = builder.periodType;
            this.startTime = builder.startTime;
            this.tenantId = builder.tenantId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StatPeriod create() {
            return builder().build();
        }

        /**
         * @return abbreviation
         */
        public String getAbbreviation() {
            return this.abbreviation;
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return endTime
         */
        public String getEndTime() {
            return this.endTime;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return logicSwitch
         */
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return periodEnd
         */
        public String getPeriodEnd() {
            return this.periodEnd;
        }

        /**
         * @return periodStart
         */
        public String getPeriodStart() {
            return this.periodStart;
        }

        /**
         * @return periodType
         */
        public Integer getPeriodType() {
            return this.periodType;
        }

        /**
         * @return startTime
         */
        public String getStartTime() {
            return this.startTime;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        public static final class Builder {
            private String abbreviation; 
            private String bizOwner; 
            private String bizOwnerName; 
            private String cn; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String des; 
            private String endTime; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private Boolean logicSwitch; 
            private String name; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private String periodEnd; 
            private String periodStart; 
            private Integer periodType; 
            private String startTime; 
            private Long tenantId; 

            private Builder() {
            } 

            private Builder(StatPeriod model) {
                this.abbreviation = model.abbreviation;
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.cn = model.cn;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.des = model.des;
                this.endTime = model.endTime;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.logicSwitch = model.logicSwitch;
                this.name = model.name;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.periodEnd = model.periodEnd;
                this.periodStart = model.periodStart;
                this.periodType = model.periodType;
                this.startTime = model.startTime;
                this.tenantId = model.tenantId;
            } 

            /**
             * <p>The abbreviation used to identify the statistical window, such as 1d for the last day. Use the period Id for filtering.</p>
             * 
             * <strong>example:</strong>
             * <p>1d</p>
             */
            public Builder abbreviation(String abbreviation) {
                this.abbreviation = abbreviation;
                return this;
            }

            /**
             * <p>The user ID of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The Chinese name of the statistical period used for display in the console. For the corresponding English name, refer to Name.</p>
             * 
             * <strong>example:</strong>
             * <p>最近1天</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The user ID of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the statistical period. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Description of the last 1 day</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The end time of the specified time range, in the yyyy-MM-dd HH:mm:ss format. If an expression is used, refer to PeriodEnd.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 23:59:59</p>
             */
            public Builder endTime(String endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The identifier of the statistical period. When filtering by statistical period, convert this value to a string and place it in the StatPeriod array.</p>
             * 
             * <strong>example:</strong>
             * <p>120023</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user ID of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>Specifies whether a period expression is configured. If the value is true, view the calculation expression of the time window through PeriodStart and PeriodEnd.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder logicSwitch(Boolean logicSwitch) {
                this.logicSwitch = logicSwitch;
                return this;
            }

            /**
             * <p>The English name of the statistical period. To display the Chinese name, read the Cn field.</p>
             * 
             * <strong>example:</strong>
             * <p>1d</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The end configuration of the statistical window relative to the baseline period. Read this value based on the original period definition.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;${bizdate}&quot;</p>
             */
            public Builder periodEnd(String periodEnd) {
                this.periodEnd = periodEnd;
                return this;
            }

            /**
             * <p>The start configuration of the statistical window relative to the baseline period. Read this value based on the original period definition.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;${bizdate}&quot;</p>
             */
            public Builder periodStart(String periodStart) {
                this.periodStart = periodStart;
                return this;
            }

            /**
             * <p>The calculation period type. Valid values: 1: Day. 2: Hour. 3: Minute. Select the corresponding calculation logic based on the period.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodType(Integer periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The start time of the specified time range, in the yyyy-MM-dd HH:mm:ss format. If an expression is used, refer to PeriodStart.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 00:00:00</p>
             */
            public Builder startTime(String startTime) {
                this.startTime = startTime;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            public StatPeriod build() {
                return new StatPeriod(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class VersionDTO extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("ExistPublished")
        private Boolean existPublished;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private Long modelId;

        @com.aliyun.core.annotation.NameInMap("OneDataType")
        private String oneDataType;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        @com.aliyun.core.annotation.NameInMap("UserName")
        private String userName;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private VersionDTO(Builder builder) {
            this.comment = builder.comment;
            this.existPublished = builder.existPublished;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.id = builder.id;
            this.modelId = builder.modelId;
            this.oneDataType = builder.oneDataType;
            this.tenantId = builder.tenantId;
            this.userId = builder.userId;
            this.userName = builder.userName;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VersionDTO create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return existPublished
         */
        public Boolean getExistPublished() {
            return this.existPublished;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return modelId
         */
        public Long getModelId() {
            return this.modelId;
        }

        /**
         * @return oneDataType
         */
        public String getOneDataType() {
            return this.oneDataType;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        /**
         * @return userName
         */
        public String getUserName() {
            return this.userName;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String comment; 
            private Boolean existPublished; 
            private String gmtCreate; 
            private String gmtModified; 
            private Long id; 
            private Long modelId; 
            private String oneDataType; 
            private Long tenantId; 
            private String userId; 
            private String userName; 
            private String version; 

            private Builder() {
            } 

            private Builder(VersionDTO model) {
                this.comment = model.comment;
                this.existPublished = model.existPublished;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.id = model.id;
                this.modelId = model.modelId;
                this.oneDataType = model.oneDataType;
                this.tenantId = model.tenantId;
                this.userId = model.userId;
                this.userName = model.userName;
                this.version = model.version;
            } 

            /**
             * <p>The change description provided when this version was submitted.</p>
             * 
             * <strong>example:</strong>
             * <p>Supplement payment definition</p>
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * <p>Indicates whether this version has a publish record. You still need to specify the version number to view the version content.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder existPublished(Boolean existPublished) {
                this.existPublished = existPublished;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The identifier of the version record. Use ModelId and Version when querying version details.</p>
             * 
             * <strong>example:</strong>
             * <p>902</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The identifier of the modeling object corresponding to the current version. Pass this value as Id when querying the details of this version.</p>
             * 
             * <strong>example:</strong>
             * <p>223556</p>
             */
            public Builder modelId(Long modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The value is DERIVED_INDEX, which indicates that this version belongs to a derived metric.</p>
             * 
             * <strong>example:</strong>
             * <p>DERIVED_INDEX</p>
             */
            public Builder oneDataType(String oneDataType) {
                this.oneDataType = oneDataType;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The identifier of the user who generated this version.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            /**
             * <p>The display name of the user who generated this version.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder userName(String userName) {
                this.userName = userName;
                return this;
            }

            /**
             * <p>After selecting this version, pass the field value as a string to the ModelVersion parameter of the corresponding version details API operation.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public VersionDTO build() {
                return new VersionDTO(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetDerivedIndexVersionResponseBody} extends {@link TeaModel}
     *
     * <p>GetDerivedIndexVersionResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BizOwner")
        private String bizOwner;

        @com.aliyun.core.annotation.NameInMap("BizOwnerName")
        private String bizOwnerName;

        @com.aliyun.core.annotation.NameInMap("CatalogDTOS")
        private java.util.List<CatalogDTOS> catalogDTOS;

        @com.aliyun.core.annotation.NameInMap("Cn")
        private String cn;

        @com.aliyun.core.annotation.NameInMap("Code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("ComputeType")
        private Integer computeType;

        @com.aliyun.core.annotation.NameInMap("ConstructionFlag")
        private Boolean constructionFlag;

        @com.aliyun.core.annotation.NameInMap("DataDomain")
        private DataDomain dataDomain;

        @com.aliyun.core.annotation.NameInMap("DataDomainId")
        private Long dataDomainId;

        @com.aliyun.core.annotation.NameInMap("DataOwner")
        private String dataOwner;

        @com.aliyun.core.annotation.NameInMap("DataOwnerName")
        private String dataOwnerName;

        @com.aliyun.core.annotation.NameInMap("DataType")
        private String dataType;

        @com.aliyun.core.annotation.NameInMap("Des")
        private String des;

        @com.aliyun.core.annotation.NameInMap("DimIds")
        private java.util.List<Long> dimIds;

        @com.aliyun.core.annotation.NameInMap("DispatchFrequency")
        private Integer dispatchFrequency;

        @com.aliyun.core.annotation.NameInMap("DomainSummaryId")
        private Long domainSummaryId;

        @com.aliyun.core.annotation.NameInMap("DomainSummaryName")
        private String domainSummaryName;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("FileName")
        private String fileName;

        @com.aliyun.core.annotation.NameInMap("FileOwnerName")
        private String fileOwnerName;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private String gmtCreate;

        @com.aliyun.core.annotation.NameInMap("GmtModified")
        private String gmtModified;

        @com.aliyun.core.annotation.NameInMap("GranularityCn")
        private String granularityCn;

        @com.aliyun.core.annotation.NameInMap("GranularityId")
        private Long granularityId;

        @com.aliyun.core.annotation.NameInMap("HasProd")
        private Boolean hasProd;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("LastModifier")
        private String lastModifier;

        @com.aliyun.core.annotation.NameInMap("LastModifierName")
        private String lastModifierName;

        @com.aliyun.core.annotation.NameInMap("LifeCycle")
        private Integer lifeCycle;

        @com.aliyun.core.annotation.NameInMap("Logic")
        private String logic;

        @com.aliyun.core.annotation.NameInMap("LogicSwitch")
        private Boolean logicSwitch;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NamingMethod")
        private Integer namingMethod;

        @com.aliyun.core.annotation.NameInMap("NeedPublish")
        private Boolean needPublish;

        @com.aliyun.core.annotation.NameInMap("OpsOwner")
        private String opsOwner;

        @com.aliyun.core.annotation.NameInMap("OpsOwnerName")
        private String opsOwnerName;

        @com.aliyun.core.annotation.NameInMap("Owner")
        private String owner;

        @com.aliyun.core.annotation.NameInMap("OwnerName")
        private String ownerName;

        @com.aliyun.core.annotation.NameInMap("ParentAtomicIndex")
        private ParentAtomicIndex parentAtomicIndex;

        @com.aliyun.core.annotation.NameInMap("ParentAtomicIndexes")
        private java.util.List<ParentAtomicIndexes> parentAtomicIndexes;

        @com.aliyun.core.annotation.NameInMap("Partitions")
        private java.util.List<Partitions> partitions;

        @com.aliyun.core.annotation.NameInMap("PathList")
        private java.util.List<PathList> pathList;

        @com.aliyun.core.annotation.NameInMap("PeriodType")
        private Integer periodType;

        @com.aliyun.core.annotation.NameInMap("PhysicalCatalogTableName")
        private String physicalCatalogTableName;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumnDataType")
        private String physicalColumnDataType;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumnDesc")
        private String physicalColumnDesc;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumnExist")
        private Boolean physicalColumnExist;

        @com.aliyun.core.annotation.NameInMap("PhysicalColumnName")
        private String physicalColumnName;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableDesc")
        private String physicalTableDesc;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableExist")
        private Boolean physicalTableExist;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableGuid")
        private String physicalTableGuid;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableLifeCycle")
        private Integer physicalTableLifeCycle;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableName")
        private String physicalTableName;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableNodeId")
        private String physicalTableNodeId;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableOwnerName")
        private String physicalTableOwnerName;

        @com.aliyun.core.annotation.NameInMap("PhysicalTableUpdateFrequency")
        private String physicalTableUpdateFrequency;

        @com.aliyun.core.annotation.NameInMap("Project")
        private Project project;

        @com.aliyun.core.annotation.NameInMap("ServitizationStatus")
        private Integer servitizationStatus;

        @com.aliyun.core.annotation.NameInMap("SourceMetrics")
        private java.util.Map<String, ?> sourceMetrics;

        @com.aliyun.core.annotation.NameInMap("StatPeriod")
        private StatPeriod statPeriod;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("TenantId")
        private Long tenantId;

        @com.aliyun.core.annotation.NameInMap("UnitId")
        private Long unitId;

        @com.aliyun.core.annotation.NameInMap("UnitName")
        private String unitName;

        @com.aliyun.core.annotation.NameInMap("UnitSummaryId")
        private Long unitSummaryId;

        @com.aliyun.core.annotation.NameInMap("UnitSummaryName")
        private String unitSummaryName;

        @com.aliyun.core.annotation.NameInMap("UnitType")
        private Long unitType;

        @com.aliyun.core.annotation.NameInMap("VersionDTO")
        private VersionDTO versionDTO;

        private Data(Builder builder) {
            this.bizOwner = builder.bizOwner;
            this.bizOwnerName = builder.bizOwnerName;
            this.catalogDTOS = builder.catalogDTOS;
            this.cn = builder.cn;
            this.code = builder.code;
            this.computeType = builder.computeType;
            this.constructionFlag = builder.constructionFlag;
            this.dataDomain = builder.dataDomain;
            this.dataDomainId = builder.dataDomainId;
            this.dataOwner = builder.dataOwner;
            this.dataOwnerName = builder.dataOwnerName;
            this.dataType = builder.dataType;
            this.des = builder.des;
            this.dimIds = builder.dimIds;
            this.dispatchFrequency = builder.dispatchFrequency;
            this.domainSummaryId = builder.domainSummaryId;
            this.domainSummaryName = builder.domainSummaryName;
            this.fileId = builder.fileId;
            this.fileName = builder.fileName;
            this.fileOwnerName = builder.fileOwnerName;
            this.gmtCreate = builder.gmtCreate;
            this.gmtModified = builder.gmtModified;
            this.granularityCn = builder.granularityCn;
            this.granularityId = builder.granularityId;
            this.hasProd = builder.hasProd;
            this.id = builder.id;
            this.lastModifier = builder.lastModifier;
            this.lastModifierName = builder.lastModifierName;
            this.lifeCycle = builder.lifeCycle;
            this.logic = builder.logic;
            this.logicSwitch = builder.logicSwitch;
            this.name = builder.name;
            this.namingMethod = builder.namingMethod;
            this.needPublish = builder.needPublish;
            this.opsOwner = builder.opsOwner;
            this.opsOwnerName = builder.opsOwnerName;
            this.owner = builder.owner;
            this.ownerName = builder.ownerName;
            this.parentAtomicIndex = builder.parentAtomicIndex;
            this.parentAtomicIndexes = builder.parentAtomicIndexes;
            this.partitions = builder.partitions;
            this.pathList = builder.pathList;
            this.periodType = builder.periodType;
            this.physicalCatalogTableName = builder.physicalCatalogTableName;
            this.physicalColumnDataType = builder.physicalColumnDataType;
            this.physicalColumnDesc = builder.physicalColumnDesc;
            this.physicalColumnExist = builder.physicalColumnExist;
            this.physicalColumnName = builder.physicalColumnName;
            this.physicalTableDesc = builder.physicalTableDesc;
            this.physicalTableExist = builder.physicalTableExist;
            this.physicalTableGuid = builder.physicalTableGuid;
            this.physicalTableLifeCycle = builder.physicalTableLifeCycle;
            this.physicalTableName = builder.physicalTableName;
            this.physicalTableNodeId = builder.physicalTableNodeId;
            this.physicalTableOwnerName = builder.physicalTableOwnerName;
            this.physicalTableUpdateFrequency = builder.physicalTableUpdateFrequency;
            this.project = builder.project;
            this.servitizationStatus = builder.servitizationStatus;
            this.sourceMetrics = builder.sourceMetrics;
            this.statPeriod = builder.statPeriod;
            this.status = builder.status;
            this.tenantId = builder.tenantId;
            this.unitId = builder.unitId;
            this.unitName = builder.unitName;
            this.unitSummaryId = builder.unitSummaryId;
            this.unitSummaryName = builder.unitSummaryName;
            this.unitType = builder.unitType;
            this.versionDTO = builder.versionDTO;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return bizOwner
         */
        public String getBizOwner() {
            return this.bizOwner;
        }

        /**
         * @return bizOwnerName
         */
        public String getBizOwnerName() {
            return this.bizOwnerName;
        }

        /**
         * @return catalogDTOS
         */
        public java.util.List<CatalogDTOS> getCatalogDTOS() {
            return this.catalogDTOS;
        }

        /**
         * @return cn
         */
        public String getCn() {
            return this.cn;
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return computeType
         */
        public Integer getComputeType() {
            return this.computeType;
        }

        /**
         * @return constructionFlag
         */
        public Boolean getConstructionFlag() {
            return this.constructionFlag;
        }

        /**
         * @return dataDomain
         */
        public DataDomain getDataDomain() {
            return this.dataDomain;
        }

        /**
         * @return dataDomainId
         */
        public Long getDataDomainId() {
            return this.dataDomainId;
        }

        /**
         * @return dataOwner
         */
        public String getDataOwner() {
            return this.dataOwner;
        }

        /**
         * @return dataOwnerName
         */
        public String getDataOwnerName() {
            return this.dataOwnerName;
        }

        /**
         * @return dataType
         */
        public String getDataType() {
            return this.dataType;
        }

        /**
         * @return des
         */
        public String getDes() {
            return this.des;
        }

        /**
         * @return dimIds
         */
        public java.util.List<Long> getDimIds() {
            return this.dimIds;
        }

        /**
         * @return dispatchFrequency
         */
        public Integer getDispatchFrequency() {
            return this.dispatchFrequency;
        }

        /**
         * @return domainSummaryId
         */
        public Long getDomainSummaryId() {
            return this.domainSummaryId;
        }

        /**
         * @return domainSummaryName
         */
        public String getDomainSummaryName() {
            return this.domainSummaryName;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return fileName
         */
        public String getFileName() {
            return this.fileName;
        }

        /**
         * @return fileOwnerName
         */
        public String getFileOwnerName() {
            return this.fileOwnerName;
        }

        /**
         * @return gmtCreate
         */
        public String getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return gmtModified
         */
        public String getGmtModified() {
            return this.gmtModified;
        }

        /**
         * @return granularityCn
         */
        public String getGranularityCn() {
            return this.granularityCn;
        }

        /**
         * @return granularityId
         */
        public Long getGranularityId() {
            return this.granularityId;
        }

        /**
         * @return hasProd
         */
        public Boolean getHasProd() {
            return this.hasProd;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return lastModifier
         */
        public String getLastModifier() {
            return this.lastModifier;
        }

        /**
         * @return lastModifierName
         */
        public String getLastModifierName() {
            return this.lastModifierName;
        }

        /**
         * @return lifeCycle
         */
        public Integer getLifeCycle() {
            return this.lifeCycle;
        }

        /**
         * @return logic
         */
        public String getLogic() {
            return this.logic;
        }

        /**
         * @return logicSwitch
         */
        public Boolean getLogicSwitch() {
            return this.logicSwitch;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return namingMethod
         */
        public Integer getNamingMethod() {
            return this.namingMethod;
        }

        /**
         * @return needPublish
         */
        public Boolean getNeedPublish() {
            return this.needPublish;
        }

        /**
         * @return opsOwner
         */
        public String getOpsOwner() {
            return this.opsOwner;
        }

        /**
         * @return opsOwnerName
         */
        public String getOpsOwnerName() {
            return this.opsOwnerName;
        }

        /**
         * @return owner
         */
        public String getOwner() {
            return this.owner;
        }

        /**
         * @return ownerName
         */
        public String getOwnerName() {
            return this.ownerName;
        }

        /**
         * @return parentAtomicIndex
         */
        public ParentAtomicIndex getParentAtomicIndex() {
            return this.parentAtomicIndex;
        }

        /**
         * @return parentAtomicIndexes
         */
        public java.util.List<ParentAtomicIndexes> getParentAtomicIndexes() {
            return this.parentAtomicIndexes;
        }

        /**
         * @return partitions
         */
        public java.util.List<Partitions> getPartitions() {
            return this.partitions;
        }

        /**
         * @return pathList
         */
        public java.util.List<PathList> getPathList() {
            return this.pathList;
        }

        /**
         * @return periodType
         */
        public Integer getPeriodType() {
            return this.periodType;
        }

        /**
         * @return physicalCatalogTableName
         */
        public String getPhysicalCatalogTableName() {
            return this.physicalCatalogTableName;
        }

        /**
         * @return physicalColumnDataType
         */
        public String getPhysicalColumnDataType() {
            return this.physicalColumnDataType;
        }

        /**
         * @return physicalColumnDesc
         */
        public String getPhysicalColumnDesc() {
            return this.physicalColumnDesc;
        }

        /**
         * @return physicalColumnExist
         */
        public Boolean getPhysicalColumnExist() {
            return this.physicalColumnExist;
        }

        /**
         * @return physicalColumnName
         */
        public String getPhysicalColumnName() {
            return this.physicalColumnName;
        }

        /**
         * @return physicalTableDesc
         */
        public String getPhysicalTableDesc() {
            return this.physicalTableDesc;
        }

        /**
         * @return physicalTableExist
         */
        public Boolean getPhysicalTableExist() {
            return this.physicalTableExist;
        }

        /**
         * @return physicalTableGuid
         */
        public String getPhysicalTableGuid() {
            return this.physicalTableGuid;
        }

        /**
         * @return physicalTableLifeCycle
         */
        public Integer getPhysicalTableLifeCycle() {
            return this.physicalTableLifeCycle;
        }

        /**
         * @return physicalTableName
         */
        public String getPhysicalTableName() {
            return this.physicalTableName;
        }

        /**
         * @return physicalTableNodeId
         */
        public String getPhysicalTableNodeId() {
            return this.physicalTableNodeId;
        }

        /**
         * @return physicalTableOwnerName
         */
        public String getPhysicalTableOwnerName() {
            return this.physicalTableOwnerName;
        }

        /**
         * @return physicalTableUpdateFrequency
         */
        public String getPhysicalTableUpdateFrequency() {
            return this.physicalTableUpdateFrequency;
        }

        /**
         * @return project
         */
        public Project getProject() {
            return this.project;
        }

        /**
         * @return servitizationStatus
         */
        public Integer getServitizationStatus() {
            return this.servitizationStatus;
        }

        /**
         * @return sourceMetrics
         */
        public java.util.Map<String, ?> getSourceMetrics() {
            return this.sourceMetrics;
        }

        /**
         * @return statPeriod
         */
        public StatPeriod getStatPeriod() {
            return this.statPeriod;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return tenantId
         */
        public Long getTenantId() {
            return this.tenantId;
        }

        /**
         * @return unitId
         */
        public Long getUnitId() {
            return this.unitId;
        }

        /**
         * @return unitName
         */
        public String getUnitName() {
            return this.unitName;
        }

        /**
         * @return unitSummaryId
         */
        public Long getUnitSummaryId() {
            return this.unitSummaryId;
        }

        /**
         * @return unitSummaryName
         */
        public String getUnitSummaryName() {
            return this.unitSummaryName;
        }

        /**
         * @return unitType
         */
        public Long getUnitType() {
            return this.unitType;
        }

        /**
         * @return versionDTO
         */
        public VersionDTO getVersionDTO() {
            return this.versionDTO;
        }

        public static final class Builder {
            private String bizOwner; 
            private String bizOwnerName; 
            private java.util.List<CatalogDTOS> catalogDTOS; 
            private String cn; 
            private String code; 
            private Integer computeType; 
            private Boolean constructionFlag; 
            private DataDomain dataDomain; 
            private Long dataDomainId; 
            private String dataOwner; 
            private String dataOwnerName; 
            private String dataType; 
            private String des; 
            private java.util.List<Long> dimIds; 
            private Integer dispatchFrequency; 
            private Long domainSummaryId; 
            private String domainSummaryName; 
            private String fileId; 
            private String fileName; 
            private String fileOwnerName; 
            private String gmtCreate; 
            private String gmtModified; 
            private String granularityCn; 
            private Long granularityId; 
            private Boolean hasProd; 
            private Long id; 
            private String lastModifier; 
            private String lastModifierName; 
            private Integer lifeCycle; 
            private String logic; 
            private Boolean logicSwitch; 
            private String name; 
            private Integer namingMethod; 
            private Boolean needPublish; 
            private String opsOwner; 
            private String opsOwnerName; 
            private String owner; 
            private String ownerName; 
            private ParentAtomicIndex parentAtomicIndex; 
            private java.util.List<ParentAtomicIndexes> parentAtomicIndexes; 
            private java.util.List<Partitions> partitions; 
            private java.util.List<PathList> pathList; 
            private Integer periodType; 
            private String physicalCatalogTableName; 
            private String physicalColumnDataType; 
            private String physicalColumnDesc; 
            private Boolean physicalColumnExist; 
            private String physicalColumnName; 
            private String physicalTableDesc; 
            private Boolean physicalTableExist; 
            private String physicalTableGuid; 
            private Integer physicalTableLifeCycle; 
            private String physicalTableName; 
            private String physicalTableNodeId; 
            private String physicalTableOwnerName; 
            private String physicalTableUpdateFrequency; 
            private Project project; 
            private Integer servitizationStatus; 
            private java.util.Map<String, ?> sourceMetrics; 
            private StatPeriod statPeriod; 
            private Integer status; 
            private Long tenantId; 
            private Long unitId; 
            private String unitName; 
            private Long unitSummaryId; 
            private String unitSummaryName; 
            private Long unitType; 
            private VersionDTO versionDTO; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.bizOwner = model.bizOwner;
                this.bizOwnerName = model.bizOwnerName;
                this.catalogDTOS = model.catalogDTOS;
                this.cn = model.cn;
                this.code = model.code;
                this.computeType = model.computeType;
                this.constructionFlag = model.constructionFlag;
                this.dataDomain = model.dataDomain;
                this.dataDomainId = model.dataDomainId;
                this.dataOwner = model.dataOwner;
                this.dataOwnerName = model.dataOwnerName;
                this.dataType = model.dataType;
                this.des = model.des;
                this.dimIds = model.dimIds;
                this.dispatchFrequency = model.dispatchFrequency;
                this.domainSummaryId = model.domainSummaryId;
                this.domainSummaryName = model.domainSummaryName;
                this.fileId = model.fileId;
                this.fileName = model.fileName;
                this.fileOwnerName = model.fileOwnerName;
                this.gmtCreate = model.gmtCreate;
                this.gmtModified = model.gmtModified;
                this.granularityCn = model.granularityCn;
                this.granularityId = model.granularityId;
                this.hasProd = model.hasProd;
                this.id = model.id;
                this.lastModifier = model.lastModifier;
                this.lastModifierName = model.lastModifierName;
                this.lifeCycle = model.lifeCycle;
                this.logic = model.logic;
                this.logicSwitch = model.logicSwitch;
                this.name = model.name;
                this.namingMethod = model.namingMethod;
                this.needPublish = model.needPublish;
                this.opsOwner = model.opsOwner;
                this.opsOwnerName = model.opsOwnerName;
                this.owner = model.owner;
                this.ownerName = model.ownerName;
                this.parentAtomicIndex = model.parentAtomicIndex;
                this.parentAtomicIndexes = model.parentAtomicIndexes;
                this.partitions = model.partitions;
                this.pathList = model.pathList;
                this.periodType = model.periodType;
                this.physicalCatalogTableName = model.physicalCatalogTableName;
                this.physicalColumnDataType = model.physicalColumnDataType;
                this.physicalColumnDesc = model.physicalColumnDesc;
                this.physicalColumnExist = model.physicalColumnExist;
                this.physicalColumnName = model.physicalColumnName;
                this.physicalTableDesc = model.physicalTableDesc;
                this.physicalTableExist = model.physicalTableExist;
                this.physicalTableGuid = model.physicalTableGuid;
                this.physicalTableLifeCycle = model.physicalTableLifeCycle;
                this.physicalTableName = model.physicalTableName;
                this.physicalTableNodeId = model.physicalTableNodeId;
                this.physicalTableOwnerName = model.physicalTableOwnerName;
                this.physicalTableUpdateFrequency = model.physicalTableUpdateFrequency;
                this.project = model.project;
                this.servitizationStatus = model.servitizationStatus;
                this.sourceMetrics = model.sourceMetrics;
                this.statPeriod = model.statPeriod;
                this.status = model.status;
                this.tenantId = model.tenantId;
                this.unitId = model.unitId;
                this.unitName = model.unitName;
                this.unitSummaryId = model.unitSummaryId;
                this.unitSummaryName = model.unitSummaryName;
                this.unitType = model.unitType;
                this.versionDTO = model.versionDTO;
            } 

            /**
             * <p>The user ID of the business owner responsible for the business definition.</p>
             * 
             * <strong>example:</strong>
             * <p>10002</p>
             */
            public Builder bizOwner(String bizOwner) {
                this.bizOwner = bizOwner;
                return this;
            }

            /**
             * <p>The display name of the business owner for this record. Use BizOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder bizOwnerName(String bizOwnerName) {
                this.bizOwnerName = bizOwnerName;
                return this;
            }

            /**
             * <p>The catalog information of the metric. When filtering by catalog, convert the Id to a string and populate the DerivedIndexFilterCriteria.IndexCatalog array.</p>
             */
            public Builder catalogDTOS(java.util.List<CatalogDTOS> catalogDTOS) {
                this.catalogDTOS = catalogDTOS;
                return this;
            }

            /**
             * <p>The Chinese name of the derived metric displayed in the console. For the English name, see Name.</p>
             * 
             * <strong>example:</strong>
             * <p>近一天支付笔数</p>
             */
            public Builder cn(String cn) {
                this.cn = cn;
                return this;
            }

            /**
             * <p>The metric code saved in the business model. This is different from the outer request status code in the response.</p>
             * 
             * <strong>example:</strong>
             * <p>DPBHKCL04C</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>Valid values:</p>
             * <ul>
             * <li>1: Automatic coding.</li>
             * <li>2: Expert coding.</li>
             * <li>3: External table registration.</li>
             * <li>4: Dedicated for derived metrics.
             * The registration type may be returned when querying history records.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder computeType(Integer computeType) {
                this.computeType = computeType;
                return this;
            }

            /**
             * <p>Indicates whether the metric is materialized. A value of true indicates that the metric is materialized as a field. To check whether a corresponding version exists in the production environment, see HasProd.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder constructionFlag(Boolean constructionFlag) {
                this.constructionFlag = constructionFlag;
                return this;
            }

            /**
             * <p>The information about the data domain to which the metric belongs, including the current level ID, name, and parent data domain ID. You can use this information to locate the business ownership.</p>
             */
            public Builder dataDomain(DataDomain dataDomain) {
                this.dataDomain = dataDomain;
                return this;
            }

            /**
             * <p>The ID of the data domain to which the resource belongs. This ID is used separately from the business segment ID.</p>
             * 
             * <strong>example:</strong>
             * <p>214510</p>
             */
            public Builder dataDomainId(Long dataDomainId) {
                this.dataDomainId = dataDomainId;
                return this;
            }

            /**
             * <p>The user ID of the data owner responsible for data management.</p>
             * 
             * <strong>example:</strong>
             * <p>10003</p>
             */
            public Builder dataOwner(String dataOwner) {
                this.dataOwner = dataOwner;
                return this;
            }

            /**
             * <p>The display name of the data owner for this record. Use DataOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder dataOwnerName(String dataOwnerName) {
                this.dataOwnerName = dataOwnerName;
                return this;
            }

            /**
             * <p>The data type of the calculation result, such as BIGINT, DOUBLE, or STRING. The specific data type is determined by the metric definition and the computing engine.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder dataType(String dataType) {
                this.dataType = dataType;
                return this;
            }

            /**
             * <p>The business meaning or usage instructions of the derived metric. This field can be empty if not specified.</p>
             * 
             * <strong>example:</strong>
             * <p>Description of the number of payments in the last day</p>
             */
            public Builder des(String des) {
                this.des = des;
                return this;
            }

            /**
             * <p>The list of dimension IDs included in the statistical granularity. If a dimension appears multiple times, it must be distinguished by its role in the path.</p>
             */
            public Builder dimIds(java.util.List<Long> dimIds) {
                this.dimIds = dimIds;
                return this;
            }

            /**
             * <p>The scheduling frequency. Valid values: 1 (monthly), 2 (weekly), 3 (daily), 4 (hourly), and 5 (minutely). The frequency and statistical period are configured separately.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder dispatchFrequency(Integer dispatchFrequency) {
                this.dispatchFrequency = dispatchFrequency;
                return this;
            }

            /**
             * <p>The identifier of the data unit summary table to which the metric belongs. For the segment-level summary table, see UnitSummaryId.</p>
             * 
             * <strong>example:</strong>
             * <p>800</p>
             */
            public Builder domainSummaryId(Long domainSummaryId) {
                this.domainSummaryId = domainSummaryId;
                return this;
            }

            /**
             * <p>The name of the data unit summary logical table associated with the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>dws_all</p>
             */
            public Builder domainSummaryName(String domainSummaryName) {
                this.domainSummaryName = domainSummaryName;
                return this;
            }

            /**
             * <p>The identifier of the associated development task when expert coding is used.</p>
             * 
             * <strong>example:</strong>
             * <p>910</p>
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The name of the development task associated with the metric when expert coding is used.</p>
             * 
             * <strong>example:</strong>
             * <p>payment_daily</p>
             */
            public Builder fileName(String fileName) {
                this.fileName = fileName;
                return this;
            }

            /**
             * <p>The name of the owner of the associated development task when expert coding is used.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder fileOwnerName(String fileOwnerName) {
                this.fileOwnerName = fileOwnerName;
                return this;
            }

            /**
             * <p>The time when the record was first created. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:00:00</p>
             */
            public Builder gmtCreate(String gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The time when the record was last updated. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-18 10:15:00</p>
             */
            public Builder gmtModified(String gmtModified) {
                this.gmtModified = gmtModified;
                return this;
            }

            /**
             * <p>The Chinese name of the statistical granularity, which describes the business granularity represented by each aggregation result.</p>
             * 
             * <strong>example:</strong>
             * <p>买家</p>
             */
            public Builder granularityCn(String granularityCn) {
                this.granularityCn = granularityCn;
                return this;
            }

            /**
             * <p>The ID of the statistical granularity, which identifies the dimensions by which the metric is aggregated. When filtering by granularity, convert this value to a string and pass it to the DerivedIndexFilterCriteria.GranularityId array.</p>
             * 
             * <strong>example:</strong>
             * <p>223551</p>
             */
            public Builder granularityId(Long granularityId) {
                this.granularityId = granularityId;
                return this;
            }

            /**
             * <p>Indicates whether a production version is available. A value of true indicates that a corresponding record exists in the production environment. This does not mean that the latest modification has been published.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder hasProd(Boolean hasProd) {
                this.hasProd = hasProd;
                return this;
            }

            /**
             * <p>The object ID used to query the details of a derived metric. Pass this value to the Id parameter of GetDerivedIndex.</p>
             * 
             * <strong>example:</strong>
             * <p>223556</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The user ID of the user who last modified this record.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder lastModifier(String lastModifier) {
                this.lastModifier = lastModifier;
                return this;
            }

            /**
             * <p>The display name of the last modifier for this record. Use LastModifier to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder lastModifierName(String lastModifierName) {
                this.lastModifierName = lastModifierName;
                return this;
            }

            /**
             * <p>The data retention period in days.</p>
             * 
             * <strong>example:</strong>
             * <p>365</p>
             */
            public Builder lifeCycle(Integer lifeCycle) {
                this.lifeCycle = lifeCycle;
                return this;
            }

            /**
             * <p>The calculation definition of the metric. For auto-coded metrics, this is interpreted in combination with the parent atomic metric, business filter, granularity, and statistical period.</p>
             * 
             * <strong>example:</strong>
             * <p>SELECT COUNT(rpc_amount) FROM fct_c21c3ac0af</p>
             */
            public Builder logic(String logic) {
                this.logic = logic;
                return this;
            }

            /**
             * <p>Indicates whether a calculation expression is configured. For auto-coded metrics, view the statistical criteria in combination with the parent atomic metric and path.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder logicSwitch(Boolean logicSwitch) {
                this.logicSwitch = logicSwitch;
                return this;
            }

            /**
             * <p>The English name of the derived metric. To display the Chinese name, read the Cn field.</p>
             * 
             * <strong>example:</strong>
             * <p>c21c3ac0ad</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The naming method. Valid values: 0: Generated based on naming conventions. 1: Custom name.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder namingMethod(Integer namingMethod) {
                this.namingMethod = namingMethod;
                return this;
            }

            /**
             * <p>Indicates whether the current changes need to be published. A value of true indicates that the changes still require publishing. For dual-environment projects, you must separately complete production publishing after a successful submission.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder needPublish(Boolean needPublish) {
                this.needPublish = needPublish;
                return this;
            }

            /**
             * <p>The user ID of the O&amp;M owner responsible for daily operations and maintenance.</p>
             * 
             * <strong>example:</strong>
             * <p>10004</p>
             */
            public Builder opsOwner(String opsOwner) {
                this.opsOwner = opsOwner;
                return this;
            }

            /**
             * <p>The display name of the O&amp;M owner for this record. Use OpsOwner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder opsOwnerName(String opsOwnerName) {
                this.opsOwnerName = opsOwnerName;
                return this;
            }

            /**
             * <p>The user ID of the current owner. This may differ from the creator after personnel changes.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder owner(String owner) {
                this.owner = owner;
                return this;
            }

            /**
             * <p>The display name of the owner for this record. Use Owner to identify the user.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder ownerName(String ownerName) {
                this.ownerName = ownerName;
                return this;
            }

            /**
             * <p>The parent atomic metric and its associated business filters and dimension paths. If multiple parent items exist, also check ParentAtomicIndexes.</p>
             */
            public Builder parentAtomicIndex(ParentAtomicIndex parentAtomicIndex) {
                this.parentAtomicIndex = parentAtomicIndex;
                return this;
            }

            /**
             * <p>Multiple parent atomic metrics and their respective associated business filters and dimension paths. Read them separately by parent item to avoid mixing business filters from different sources.</p>
             */
            public Builder parentAtomicIndexes(java.util.List<ParentAtomicIndexes> parentAtomicIndexes) {
                this.parentAtomicIndexes = parentAtomicIndexes;
                return this;
            }

            /**
             * <p>The logical partitions and their physical column mapping information. You can use this to verify the partition format and the existence of the corresponding columns.</p>
             */
            public Builder partitions(java.util.List<Partitions> partitions) {
                this.partitions = partitions;
                return this;
            }

            /**
             * <p>The configured statistical paths and dimension roles used to view how metrics are associated with statistical granularities. Call GetDerivedIndexOptions to retrieve available paths before creation.</p>
             */
            public Builder pathList(java.util.List<PathList> pathList) {
                this.pathList = pathList;
                return this;
            }

            /**
             * <p>The calculation period type. Valid values: 1: Day. 2: Hour. 3: Minute. Select the corresponding calculation logic based on the period.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder periodType(Integer periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The name of the physical table in the catalog. For the specific table identifier, see PhysicalTableGuid.</p>
             * 
             * <strong>example:</strong>
             * <p>dws_all</p>
             */
            public Builder physicalCatalogTableName(String physicalCatalogTableName) {
                this.physicalCatalogTableName = physicalCatalogTableName;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The data type of the corresponding physical column, which can be used to verify the metric result mapping.</p>
             * 
             * <strong>example:</strong>
             * <p>BIGINT</p>
             */
            public Builder physicalColumnDataType(String physicalColumnDataType) {
                this.physicalColumnDataType = physicalColumnDataType;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The metadata remark of the corresponding physical column.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment amount in the last day</p>
             */
            public Builder physicalColumnDesc(String physicalColumnDesc) {
                this.physicalColumnDesc = physicalColumnDesc;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. Indicates whether the mapped column exists in the corresponding physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder physicalColumnExist(Boolean physicalColumnExist) {
                this.physicalColumnExist = physicalColumnExist;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The name of the column in the physical table that corresponds to the metric result.</p>
             * 
             * <strong>example:</strong>
             * <p>pay_amount_1d</p>
             */
            public Builder physicalColumnName(String physicalColumnName) {
                this.physicalColumnName = physicalColumnName;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The metadata remark of the associated physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>Payment summary</p>
             */
            public Builder physicalTableDesc(String physicalTableDesc) {
                this.physicalTableDesc = physicalTableDesc;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. Indicates whether the associated physical table exists, which does not mean that the table already contains data.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder physicalTableExist(Boolean physicalTableExist) {
                this.physicalTableExist = physicalTableExist;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. Used to identify the associated physical table in the metadata. The actual format depends on the computing engine.</p>
             * 
             * <strong>example:</strong>
             * <p>odps_project_dev.dws_all</p>
             */
            public Builder physicalTableGuid(String physicalTableGuid) {
                this.physicalTableGuid = physicalTableGuid;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The data retention period in days for the corresponding physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>365</p>
             */
            public Builder physicalTableLifeCycle(Integer physicalTableLifeCycle) {
                this.physicalTableLifeCycle = physicalTableLifeCycle;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The name of the physical table to which the metric results are written or mapped.</p>
             * 
             * <strong>example:</strong>
             * <p>dws_all</p>
             */
            public Builder physicalTableName(String physicalTableName) {
                this.physicalTableName = physicalTableName;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The identifier of the scheduling node that produces the physical table. This field can be empty if no associated node exists.</p>
             * 
             * <strong>example:</strong>
             * <p>911</p>
             */
            public Builder physicalTableNodeId(String physicalTableNodeId) {
                this.physicalTableNodeId = physicalTableNodeId;
                return this;
            }

            /**
             * <p>This field may be returned for externally registered metrics. The display name of the current owner of the corresponding physical table.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample user</p>
             */
            public Builder physicalTableOwnerName(String physicalTableOwnerName) {
                this.physicalTableOwnerName = physicalTableOwnerName;
                return this;
            }

            /**
             * <p>The update frequency of the associated physical table. This field may be returned for externally registered metrics.</p>
             * 
             * <strong>example:</strong>
             * <p>DAY</p>
             */
            public Builder physicalTableUpdateFrequency(String physicalTableUpdateFrequency) {
                this.physicalTableUpdateFrequency = physicalTableUpdateFrequency;
                return this;
            }

            /**
             * <p>The project to which the derived metric belongs. When querying details, use the Id value as ProjectId and ensure the query environment remains consistent.</p>
             */
            public Builder project(Project project) {
                this.project = project;
                return this;
            }

            /**
             * <p>The servitization status. Valid values: 0: Not servitized. 1: Servitization succeeded. 2: Servitization failed. This status is independent of the submit status.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder servitizationStatus(Integer servitizationStatus) {
                this.servitizationStatus = servitizationStatus;
                return this;
            }

            /**
             * <p>The mapping of source metrics referenced for calculation. Read the associated string value by key. This field may be empty if no mapping is recorded.</p>
             * 
             * <strong>example:</strong>
             * <p>{}</p>
             */
            public Builder sourceMetrics(java.util.Map<String, ?> sourceMetrics) {
                this.sourceMetrics = sourceMetrics;
                return this;
            }

            /**
             * <p>The statistical period used by the metric, including the period identifier, window boundary, and period type.</p>
             */
            public Builder statPeriod(StatPeriod statPeriod) {
                this.statPeriod = statPeriod;
                return this;
            }

            /**
             * <p>The development status. Valid values: 0: Draft. 1: Submitting. 2: Submitted. 100: In development. A submitted item in the development environment must still be published separately to the production environment.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The ID of the tenant to which this record belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>10001</p>
             */
            public Builder tenantId(Long tenantId) {
                this.tenantId = tenantId;
                return this;
            }

            /**
             * <p>The identifier of the measurement unit configured for the metric. This field may be empty if no unit is configured.</p>
             * 
             * <strong>example:</strong>
             * <p>8010</p>
             */
            public Builder unitId(Long unitId) {
                this.unitId = unitId;
                return this;
            }

            /**
             * <p>The display unit used for the result value. This field may be empty if no unit is configured.</p>
             * 
             * <strong>example:</strong>
             * <p>CNY</p>
             */
            public Builder unitName(String unitName) {
                this.unitName = unitName;
                return this;
            }

            /**
             * <p>The identifier of the summary table for the business unit to which the metric belongs. You can verify this value against the table IDs in the summary table list of the same business unit.</p>
             * 
             * <strong>example:</strong>
             * <p>223553</p>
             */
            public Builder unitSummaryId(Long unitSummaryId) {
                this.unitSummaryId = unitSummaryId;
                return this;
            }

            /**
             * <p>The name of the summary logical table for the business unit where the metric resides. This name can be used to identify the associated summary table.</p>
             * 
             * <strong>example:</strong>
             * <p>dws_c21c3ac0aon</p>
             */
            public Builder unitSummaryName(String unitSummaryName) {
                this.unitSummaryName = unitSummaryName;
                return this;
            }

            /**
             * <p>The current modeling creation process uses 0 by default. For the specific unit, refer to UnitId and UnitName.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder unitType(Long unitType) {
                this.unitType = unitType;
                return this;
            }

            /**
             * <p>The version record selected for this query. Version is the submitted version number, and ModelId is the ID of the modeling object.</p>
             */
            public Builder versionDTO(VersionDTO versionDTO) {
                this.versionDTO = versionDTO;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
