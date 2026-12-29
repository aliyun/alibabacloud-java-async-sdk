// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.csas20230120.models;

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
 * {@link GetUserDeviceResponseBody} extends {@link TeaModel}
 *
 * <p>GetUserDeviceResponseBody</p>
 */
public class GetUserDeviceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Device")
    private Device device;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private GetUserDeviceResponseBody(Builder builder) {
        this.device = builder.device;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetUserDeviceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return device
     */
    public Device getDevice() {
        return this.device;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Device device; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetUserDeviceResponseBody model) {
            this.device = model.device;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The endpoint device.</p>
         */
        public Builder device(Device device) {
            this.device = device;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>EFE7EBB2-449D-5BBB-B381-CA7839BC1649</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetUserDeviceResponseBody build() {
            return new GetUserDeviceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetUserDeviceResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserDeviceResponseBody</p>
     */
    public static class GraphicsAdapterInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DriverVersion")
        private String driverVersion;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private String memory;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private GraphicsAdapterInfo(Builder builder) {
            this.driverVersion = builder.driverVersion;
            this.memory = builder.memory;
            this.name = builder.name;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GraphicsAdapterInfo create() {
            return builder().build();
        }

        /**
         * @return driverVersion
         */
        public String getDriverVersion() {
            return this.driverVersion;
        }

        /**
         * @return memory
         */
        public String getMemory() {
            return this.memory;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String driverVersion; 
            private String memory; 
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(GraphicsAdapterInfo model) {
                this.driverVersion = model.driverVersion;
                this.memory = model.memory;
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * <p>The version number of the graphics adapter driver.</p>
             * 
             * <strong>example:</strong>
             * <p>32.0.15.6603</p>
             */
            public Builder driverVersion(String driverVersion) {
                this.driverVersion = driverVersion;
                return this;
            }

            /**
             * <p>The video memory capacity or memory sharing method of the graphics adapter. For example, 8 GB indicates a video memory capacity of 8 GB, shared indicates shared memory, and unified indicates unified memory.</p>
             * 
             * <strong>example:</strong>
             * <p>8 GB</p>
             */
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The model of the graphics adapter.</p>
             * 
             * <strong>example:</strong>
             * <p>NVIDIA GeForce RTX 4060 Laptop GPU</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The type of the graphics adapter. Valid values:</p>
             * <ul>
             * <li><strong>integrated</strong>: Integrated graphics.</li>
             * <li><strong>discrete</strong>: Discrete graphics.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>discrete</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public GraphicsAdapterInfo build() {
                return new GraphicsAdapterInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserDeviceResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserDeviceResponseBody</p>
     */
    public static class HistoryUsers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SaseUserId")
        private String saseUserId;

        @com.aliyun.core.annotation.NameInMap("Username")
        private String username;

        private HistoryUsers(Builder builder) {
            this.saseUserId = builder.saseUserId;
            this.username = builder.username;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HistoryUsers create() {
            return builder().build();
        }

        /**
         * @return saseUserId
         */
        public String getSaseUserId() {
            return this.saseUserId;
        }

        /**
         * @return username
         */
        public String getUsername() {
            return this.username;
        }

        public static final class Builder {
            private String saseUserId; 
            private String username; 

            private Builder() {
            } 

            private Builder(HistoryUsers model) {
                this.saseUserId = model.saseUserId;
                this.username = model.username;
            } 

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>su_e8f218fb171edd167c2ad917d21f53148bdefc510ca1f3c3cc0249d3643d****</p>
             */
            public Builder saseUserId(String saseUserId) {
                this.saseUserId = saseUserId;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>Ms. Zhang</p>
             */
            public Builder username(String username) {
                this.username = username;
                return this;
            }

            public HistoryUsers build() {
                return new HistoryUsers(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserDeviceResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserDeviceResponseBody</p>
     */
    public static class NetInterfaceInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("IP")
        private String ip;

        @com.aliyun.core.annotation.NameInMap("InterfaceName")
        private String interfaceName;

        @com.aliyun.core.annotation.NameInMap("IsPrimary")
        private Boolean isPrimary;

        @com.aliyun.core.annotation.NameInMap("Mac")
        private String mac;

        @com.aliyun.core.annotation.NameInMap("Model")
        private String model;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private NetInterfaceInfo(Builder builder) {
            this.ip = builder.ip;
            this.interfaceName = builder.interfaceName;
            this.isPrimary = builder.isPrimary;
            this.mac = builder.mac;
            this.model = builder.model;
            this.name = builder.name;
            this.status = builder.status;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NetInterfaceInfo create() {
            return builder().build();
        }

        /**
         * @return ip
         */
        public String getIp() {
            return this.ip;
        }

        /**
         * @return interfaceName
         */
        public String getInterfaceName() {
            return this.interfaceName;
        }

        /**
         * @return isPrimary
         */
        public Boolean getIsPrimary() {
            return this.isPrimary;
        }

        /**
         * @return mac
         */
        public String getMac() {
            return this.mac;
        }

        /**
         * @return model
         */
        public String getModel() {
            return this.model;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String ip; 
            private String interfaceName; 
            private Boolean isPrimary; 
            private String mac; 
            private String model; 
            private String name; 
            private String status; 
            private String type; 

            private Builder() {
            } 

            private Builder(NetInterfaceInfo model) {
                this.ip = model.ip;
                this.interfaceName = model.interfaceName;
                this.isPrimary = model.isPrimary;
                this.mac = model.mac;
                this.model = model.model;
                this.name = model.name;
                this.status = model.status;
                this.type = model.type;
            } 

            /**
             * <p>The IPv4 address of the network interface.</p>
             * 
             * <strong>example:</strong>
             * <p>192.168.XX.XX</p>
             */
            public Builder ip(String ip) {
                this.ip = ip;
                return this;
            }

            /**
             * <p>The alias of the network interface in Windows.</p>
             * 
             * <strong>example:</strong>
             * <p>Ethernet</p>
             */
            public Builder interfaceName(String interfaceName) {
                this.interfaceName = interfaceName;
                return this;
            }

            /**
             * <p>Indicates whether the network adapter is the primary network adapter. A value of true indicates that the network adapter is the primary network adapter, and a value of false indicates that it is not. If this field is not returned, you cannot determine whether the network adapter is the primary network adapter.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder isPrimary(Boolean isPrimary) {
                this.isPrimary = isPrimary;
                return this;
            }

            /**
             * <p>The MAC address of the network interface.</p>
             * 
             * <strong>example:</strong>
             * <p>00:16:XX:XX:7c:46</p>
             */
            public Builder mac(String mac) {
                this.mac = mac;
                return this;
            }

            /**
             * <p>The model of the NIC in macOS or Linux.</p>
             * 
             * <strong>example:</strong>
             * <p>Intel Ethernet Controller I225-V</p>
             */
            public Builder model(String model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The name of the network interface. Windows returns the device description of the NIC, while macOS and Linux return the network interface name.</p>
             * 
             * <strong>example:</strong>
             * <p>eth0</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The connection status of the network adapter. Valid values:</p>
             * <ul>
             * <li><strong>connected</strong>: Connected.</li>
             * <li><strong>disconnected</strong>: Disconnected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>connected</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The type of the network interface. Valid values:</p>
             * <ul>
             * <li><strong>wired</strong>: Wired NIC.</li>
             * <li><strong>wifi</strong>: Wireless NIC.</li>
             * <li><strong>virtual</strong>: Virtual NIC.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>wired</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public NetInterfaceInfo build() {
                return new NetInterfaceInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserDeviceResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserDeviceResponseBody</p>
     */
    public static class Processes extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cpu")
        private Double cpu;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private Integer memory;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        private Processes(Builder builder) {
            this.cpu = builder.cpu;
            this.description = builder.description;
            this.memory = builder.memory;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Processes create() {
            return builder().build();
        }

        /**
         * @return cpu
         */
        public Double getCpu() {
            return this.cpu;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return memory
         */
        public Integer getMemory() {
            return this.memory;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private Double cpu; 
            private String description; 
            private Integer memory; 
            private String name; 

            private Builder() {
            } 

            private Builder(Processes model) {
                this.cpu = model.cpu;
                this.description = model.description;
                this.memory = model.memory;
                this.name = model.name;
            } 

            /**
             * <p>The CPU usage percentage of the process.</p>
             * 
             * <strong>example:</strong>
             * <p>0.05</p>
             */
            public Builder cpu(Double cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * <p>The description of the running process.</p>
             * 
             * <strong>example:</strong>
             * <p>C:\Program Files\Google\Chrome\Application\chrome.exe</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The memory usage of the process, in MB.</p>
             * 
             * <strong>example:</strong>
             * <p>233</p>
             */
            public Builder memory(Integer memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The name of the process.</p>
             * 
             * <strong>example:</strong>
             * <p>chrome.exe</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public Processes build() {
                return new Processes(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetUserDeviceResponseBody} extends {@link TeaModel}
     *
     * <p>GetUserDeviceResponseBody</p>
     */
    public static class Device extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AppStatus")
        private String appStatus;

        @com.aliyun.core.annotation.NameInMap("AppVersion")
        private String appVersion;

        @com.aliyun.core.annotation.NameInMap("AutoLoginStatus")
        private String autoLoginStatus;

        @com.aliyun.core.annotation.NameInMap("BatteryHealthPercentage")
        private Integer batteryHealthPercentage;

        @com.aliyun.core.annotation.NameInMap("BatteryRemainingPercentage")
        private Integer batteryRemainingPercentage;

        @com.aliyun.core.annotation.NameInMap("CPU")
        private String CPU;

        @com.aliyun.core.annotation.NameInMap("City")
        private String city;

        @com.aliyun.core.annotation.NameInMap("CityEn")
        private String cityEn;

        @com.aliyun.core.annotation.NameInMap("CityZh")
        private String cityZh;

        @com.aliyun.core.annotation.NameInMap("Continent")
        private String continent;

        @com.aliyun.core.annotation.NameInMap("ContinentEn")
        private String continentEn;

        @com.aliyun.core.annotation.NameInMap("ContinentZh")
        private String continentZh;

        @com.aliyun.core.annotation.NameInMap("Country")
        private String country;

        @com.aliyun.core.annotation.NameInMap("CountryEn")
        private String countryEn;

        @com.aliyun.core.annotation.NameInMap("CountryZh")
        private String countryZh;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Department")
        private String department;

        @com.aliyun.core.annotation.NameInMap("DeviceBelong")
        private String deviceBelong;

        @com.aliyun.core.annotation.NameInMap("DeviceModel")
        private String deviceModel;

        @com.aliyun.core.annotation.NameInMap("DeviceStatus")
        private String deviceStatus;

        @com.aliyun.core.annotation.NameInMap("DeviceTag")
        private String deviceTag;

        @com.aliyun.core.annotation.NameInMap("DeviceType")
        private String deviceType;

        @com.aliyun.core.annotation.NameInMap("DeviceVersion")
        private String deviceVersion;

        @com.aliyun.core.annotation.NameInMap("Disk")
        private String disk;

        @com.aliyun.core.annotation.NameInMap("DiskAvailable")
        private Integer diskAvailable;

        @com.aliyun.core.annotation.NameInMap("DiskEncryptStatus")
        private String diskEncryptStatus;

        @com.aliyun.core.annotation.NameInMap("DiskEncryptStatusReason")
        private String diskEncryptStatusReason;

        @com.aliyun.core.annotation.NameInMap("DiskUsed")
        private Integer diskUsed;

        @com.aliyun.core.annotation.NameInMap("DlpStatus")
        private String dlpStatus;

        @com.aliyun.core.annotation.NameInMap("EdrStatus")
        private String edrStatus;

        @com.aliyun.core.annotation.NameInMap("GraphicsAdapterInfo")
        private java.util.List<GraphicsAdapterInfo> graphicsAdapterInfo;

        @com.aliyun.core.annotation.NameInMap("HistoryUsers")
        private java.util.List<HistoryUsers> historyUsers;

        @com.aliyun.core.annotation.NameInMap("Hostname")
        private String hostname;

        @com.aliyun.core.annotation.NameInMap("IaStatus")
        private String iaStatus;

        @com.aliyun.core.annotation.NameInMap("InnerIP")
        private String innerIP;

        @com.aliyun.core.annotation.NameInMap("JoinAdDomain")
        private Boolean joinAdDomain;

        @com.aliyun.core.annotation.NameInMap("Mac")
        private String mac;

        @com.aliyun.core.annotation.NameInMap("MatchDeviceGroupIds")
        private java.util.List<String> matchDeviceGroupIds;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private String memory;

        @com.aliyun.core.annotation.NameInMap("NacStatus")
        private String nacStatus;

        @com.aliyun.core.annotation.NameInMap("NetInterfaceInfo")
        private java.util.List<NetInterfaceInfo> netInterfaceInfo;

        @com.aliyun.core.annotation.NameInMap("PaStatus")
        private String paStatus;

        @com.aliyun.core.annotation.NameInMap("Processes")
        private java.util.List<Processes> processes;

        @com.aliyun.core.annotation.NameInMap("Province")
        private String province;

        @com.aliyun.core.annotation.NameInMap("ProvinceEn")
        private String provinceEn;

        @com.aliyun.core.annotation.NameInMap("ProvinceZh")
        private String provinceZh;

        @com.aliyun.core.annotation.NameInMap("SaseUserId")
        private String saseUserId;

        @com.aliyun.core.annotation.NameInMap("SharingStatus")
        private Boolean sharingStatus;

        @com.aliyun.core.annotation.NameInMap("SnBaseBoard")
        private String snBaseBoard;

        @com.aliyun.core.annotation.NameInMap("SnBios")
        private String snBios;

        @com.aliyun.core.annotation.NameInMap("SnDiskDrive")
        private String snDiskDrive;

        @com.aliyun.core.annotation.NameInMap("SnProcessor")
        private String snProcessor;

        @com.aliyun.core.annotation.NameInMap("SnSystem")
        private String snSystem;

        @com.aliyun.core.annotation.NameInMap("SrcIP")
        private String srcIP;

        @com.aliyun.core.annotation.NameInMap("TerminalInfoCollectTime")
        private Long terminalInfoCollectTime;

        @com.aliyun.core.annotation.NameInMap("TunnelDisabledUntil")
        private Long tunnelDisabledUntil;

        @com.aliyun.core.annotation.NameInMap("TunnelStatus")
        private String tunnelStatus;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        @com.aliyun.core.annotation.NameInMap("Username")
        private String username;

        @com.aliyun.core.annotation.NameInMap("Workshop")
        private String workshop;

        private Device(Builder builder) {
            this.appStatus = builder.appStatus;
            this.appVersion = builder.appVersion;
            this.autoLoginStatus = builder.autoLoginStatus;
            this.batteryHealthPercentage = builder.batteryHealthPercentage;
            this.batteryRemainingPercentage = builder.batteryRemainingPercentage;
            this.CPU = builder.CPU;
            this.city = builder.city;
            this.cityEn = builder.cityEn;
            this.cityZh = builder.cityZh;
            this.continent = builder.continent;
            this.continentEn = builder.continentEn;
            this.continentZh = builder.continentZh;
            this.country = builder.country;
            this.countryEn = builder.countryEn;
            this.countryZh = builder.countryZh;
            this.createTime = builder.createTime;
            this.department = builder.department;
            this.deviceBelong = builder.deviceBelong;
            this.deviceModel = builder.deviceModel;
            this.deviceStatus = builder.deviceStatus;
            this.deviceTag = builder.deviceTag;
            this.deviceType = builder.deviceType;
            this.deviceVersion = builder.deviceVersion;
            this.disk = builder.disk;
            this.diskAvailable = builder.diskAvailable;
            this.diskEncryptStatus = builder.diskEncryptStatus;
            this.diskEncryptStatusReason = builder.diskEncryptStatusReason;
            this.diskUsed = builder.diskUsed;
            this.dlpStatus = builder.dlpStatus;
            this.edrStatus = builder.edrStatus;
            this.graphicsAdapterInfo = builder.graphicsAdapterInfo;
            this.historyUsers = builder.historyUsers;
            this.hostname = builder.hostname;
            this.iaStatus = builder.iaStatus;
            this.innerIP = builder.innerIP;
            this.joinAdDomain = builder.joinAdDomain;
            this.mac = builder.mac;
            this.matchDeviceGroupIds = builder.matchDeviceGroupIds;
            this.memory = builder.memory;
            this.nacStatus = builder.nacStatus;
            this.netInterfaceInfo = builder.netInterfaceInfo;
            this.paStatus = builder.paStatus;
            this.processes = builder.processes;
            this.province = builder.province;
            this.provinceEn = builder.provinceEn;
            this.provinceZh = builder.provinceZh;
            this.saseUserId = builder.saseUserId;
            this.sharingStatus = builder.sharingStatus;
            this.snBaseBoard = builder.snBaseBoard;
            this.snBios = builder.snBios;
            this.snDiskDrive = builder.snDiskDrive;
            this.snProcessor = builder.snProcessor;
            this.snSystem = builder.snSystem;
            this.srcIP = builder.srcIP;
            this.terminalInfoCollectTime = builder.terminalInfoCollectTime;
            this.tunnelDisabledUntil = builder.tunnelDisabledUntil;
            this.tunnelStatus = builder.tunnelStatus;
            this.updateTime = builder.updateTime;
            this.username = builder.username;
            this.workshop = builder.workshop;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Device create() {
            return builder().build();
        }

        /**
         * @return appStatus
         */
        public String getAppStatus() {
            return this.appStatus;
        }

        /**
         * @return appVersion
         */
        public String getAppVersion() {
            return this.appVersion;
        }

        /**
         * @return autoLoginStatus
         */
        public String getAutoLoginStatus() {
            return this.autoLoginStatus;
        }

        /**
         * @return batteryHealthPercentage
         */
        public Integer getBatteryHealthPercentage() {
            return this.batteryHealthPercentage;
        }

        /**
         * @return batteryRemainingPercentage
         */
        public Integer getBatteryRemainingPercentage() {
            return this.batteryRemainingPercentage;
        }

        /**
         * @return CPU
         */
        public String getCPU() {
            return this.CPU;
        }

        /**
         * @return city
         */
        public String getCity() {
            return this.city;
        }

        /**
         * @return cityEn
         */
        public String getCityEn() {
            return this.cityEn;
        }

        /**
         * @return cityZh
         */
        public String getCityZh() {
            return this.cityZh;
        }

        /**
         * @return continent
         */
        public String getContinent() {
            return this.continent;
        }

        /**
         * @return continentEn
         */
        public String getContinentEn() {
            return this.continentEn;
        }

        /**
         * @return continentZh
         */
        public String getContinentZh() {
            return this.continentZh;
        }

        /**
         * @return country
         */
        public String getCountry() {
            return this.country;
        }

        /**
         * @return countryEn
         */
        public String getCountryEn() {
            return this.countryEn;
        }

        /**
         * @return countryZh
         */
        public String getCountryZh() {
            return this.countryZh;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return department
         */
        public String getDepartment() {
            return this.department;
        }

        /**
         * @return deviceBelong
         */
        public String getDeviceBelong() {
            return this.deviceBelong;
        }

        /**
         * @return deviceModel
         */
        public String getDeviceModel() {
            return this.deviceModel;
        }

        /**
         * @return deviceStatus
         */
        public String getDeviceStatus() {
            return this.deviceStatus;
        }

        /**
         * @return deviceTag
         */
        public String getDeviceTag() {
            return this.deviceTag;
        }

        /**
         * @return deviceType
         */
        public String getDeviceType() {
            return this.deviceType;
        }

        /**
         * @return deviceVersion
         */
        public String getDeviceVersion() {
            return this.deviceVersion;
        }

        /**
         * @return disk
         */
        public String getDisk() {
            return this.disk;
        }

        /**
         * @return diskAvailable
         */
        public Integer getDiskAvailable() {
            return this.diskAvailable;
        }

        /**
         * @return diskEncryptStatus
         */
        public String getDiskEncryptStatus() {
            return this.diskEncryptStatus;
        }

        /**
         * @return diskEncryptStatusReason
         */
        public String getDiskEncryptStatusReason() {
            return this.diskEncryptStatusReason;
        }

        /**
         * @return diskUsed
         */
        public Integer getDiskUsed() {
            return this.diskUsed;
        }

        /**
         * @return dlpStatus
         */
        public String getDlpStatus() {
            return this.dlpStatus;
        }

        /**
         * @return edrStatus
         */
        public String getEdrStatus() {
            return this.edrStatus;
        }

        /**
         * @return graphicsAdapterInfo
         */
        public java.util.List<GraphicsAdapterInfo> getGraphicsAdapterInfo() {
            return this.graphicsAdapterInfo;
        }

        /**
         * @return historyUsers
         */
        public java.util.List<HistoryUsers> getHistoryUsers() {
            return this.historyUsers;
        }

        /**
         * @return hostname
         */
        public String getHostname() {
            return this.hostname;
        }

        /**
         * @return iaStatus
         */
        public String getIaStatus() {
            return this.iaStatus;
        }

        /**
         * @return innerIP
         */
        public String getInnerIP() {
            return this.innerIP;
        }

        /**
         * @return joinAdDomain
         */
        public Boolean getJoinAdDomain() {
            return this.joinAdDomain;
        }

        /**
         * @return mac
         */
        public String getMac() {
            return this.mac;
        }

        /**
         * @return matchDeviceGroupIds
         */
        public java.util.List<String> getMatchDeviceGroupIds() {
            return this.matchDeviceGroupIds;
        }

        /**
         * @return memory
         */
        public String getMemory() {
            return this.memory;
        }

        /**
         * @return nacStatus
         */
        public String getNacStatus() {
            return this.nacStatus;
        }

        /**
         * @return netInterfaceInfo
         */
        public java.util.List<NetInterfaceInfo> getNetInterfaceInfo() {
            return this.netInterfaceInfo;
        }

        /**
         * @return paStatus
         */
        public String getPaStatus() {
            return this.paStatus;
        }

        /**
         * @return processes
         */
        public java.util.List<Processes> getProcesses() {
            return this.processes;
        }

        /**
         * @return province
         */
        public String getProvince() {
            return this.province;
        }

        /**
         * @return provinceEn
         */
        public String getProvinceEn() {
            return this.provinceEn;
        }

        /**
         * @return provinceZh
         */
        public String getProvinceZh() {
            return this.provinceZh;
        }

        /**
         * @return saseUserId
         */
        public String getSaseUserId() {
            return this.saseUserId;
        }

        /**
         * @return sharingStatus
         */
        public Boolean getSharingStatus() {
            return this.sharingStatus;
        }

        /**
         * @return snBaseBoard
         */
        public String getSnBaseBoard() {
            return this.snBaseBoard;
        }

        /**
         * @return snBios
         */
        public String getSnBios() {
            return this.snBios;
        }

        /**
         * @return snDiskDrive
         */
        public String getSnDiskDrive() {
            return this.snDiskDrive;
        }

        /**
         * @return snProcessor
         */
        public String getSnProcessor() {
            return this.snProcessor;
        }

        /**
         * @return snSystem
         */
        public String getSnSystem() {
            return this.snSystem;
        }

        /**
         * @return srcIP
         */
        public String getSrcIP() {
            return this.srcIP;
        }

        /**
         * @return terminalInfoCollectTime
         */
        public Long getTerminalInfoCollectTime() {
            return this.terminalInfoCollectTime;
        }

        /**
         * @return tunnelDisabledUntil
         */
        public Long getTunnelDisabledUntil() {
            return this.tunnelDisabledUntil;
        }

        /**
         * @return tunnelStatus
         */
        public String getTunnelStatus() {
            return this.tunnelStatus;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        /**
         * @return username
         */
        public String getUsername() {
            return this.username;
        }

        /**
         * @return workshop
         */
        public String getWorkshop() {
            return this.workshop;
        }

        public static final class Builder {
            private String appStatus; 
            private String appVersion; 
            private String autoLoginStatus; 
            private Integer batteryHealthPercentage; 
            private Integer batteryRemainingPercentage; 
            private String CPU; 
            private String city; 
            private String cityEn; 
            private String cityZh; 
            private String continent; 
            private String continentEn; 
            private String continentZh; 
            private String country; 
            private String countryEn; 
            private String countryZh; 
            private String createTime; 
            private String department; 
            private String deviceBelong; 
            private String deviceModel; 
            private String deviceStatus; 
            private String deviceTag; 
            private String deviceType; 
            private String deviceVersion; 
            private String disk; 
            private Integer diskAvailable; 
            private String diskEncryptStatus; 
            private String diskEncryptStatusReason; 
            private Integer diskUsed; 
            private String dlpStatus; 
            private String edrStatus; 
            private java.util.List<GraphicsAdapterInfo> graphicsAdapterInfo; 
            private java.util.List<HistoryUsers> historyUsers; 
            private String hostname; 
            private String iaStatus; 
            private String innerIP; 
            private Boolean joinAdDomain; 
            private String mac; 
            private java.util.List<String> matchDeviceGroupIds; 
            private String memory; 
            private String nacStatus; 
            private java.util.List<NetInterfaceInfo> netInterfaceInfo; 
            private String paStatus; 
            private java.util.List<Processes> processes; 
            private String province; 
            private String provinceEn; 
            private String provinceZh; 
            private String saseUserId; 
            private Boolean sharingStatus; 
            private String snBaseBoard; 
            private String snBios; 
            private String snDiskDrive; 
            private String snProcessor; 
            private String snSystem; 
            private String srcIP; 
            private Long terminalInfoCollectTime; 
            private Long tunnelDisabledUntil; 
            private String tunnelStatus; 
            private String updateTime; 
            private String username; 
            private String workshop; 

            private Builder() {
            } 

            private Builder(Device model) {
                this.appStatus = model.appStatus;
                this.appVersion = model.appVersion;
                this.autoLoginStatus = model.autoLoginStatus;
                this.batteryHealthPercentage = model.batteryHealthPercentage;
                this.batteryRemainingPercentage = model.batteryRemainingPercentage;
                this.CPU = model.CPU;
                this.city = model.city;
                this.cityEn = model.cityEn;
                this.cityZh = model.cityZh;
                this.continent = model.continent;
                this.continentEn = model.continentEn;
                this.continentZh = model.continentZh;
                this.country = model.country;
                this.countryEn = model.countryEn;
                this.countryZh = model.countryZh;
                this.createTime = model.createTime;
                this.department = model.department;
                this.deviceBelong = model.deviceBelong;
                this.deviceModel = model.deviceModel;
                this.deviceStatus = model.deviceStatus;
                this.deviceTag = model.deviceTag;
                this.deviceType = model.deviceType;
                this.deviceVersion = model.deviceVersion;
                this.disk = model.disk;
                this.diskAvailable = model.diskAvailable;
                this.diskEncryptStatus = model.diskEncryptStatus;
                this.diskEncryptStatusReason = model.diskEncryptStatusReason;
                this.diskUsed = model.diskUsed;
                this.dlpStatus = model.dlpStatus;
                this.edrStatus = model.edrStatus;
                this.graphicsAdapterInfo = model.graphicsAdapterInfo;
                this.historyUsers = model.historyUsers;
                this.hostname = model.hostname;
                this.iaStatus = model.iaStatus;
                this.innerIP = model.innerIP;
                this.joinAdDomain = model.joinAdDomain;
                this.mac = model.mac;
                this.matchDeviceGroupIds = model.matchDeviceGroupIds;
                this.memory = model.memory;
                this.nacStatus = model.nacStatus;
                this.netInterfaceInfo = model.netInterfaceInfo;
                this.paStatus = model.paStatus;
                this.processes = model.processes;
                this.province = model.province;
                this.provinceEn = model.provinceEn;
                this.provinceZh = model.provinceZh;
                this.saseUserId = model.saseUserId;
                this.sharingStatus = model.sharingStatus;
                this.snBaseBoard = model.snBaseBoard;
                this.snBios = model.snBios;
                this.snDiskDrive = model.snDiskDrive;
                this.snProcessor = model.snProcessor;
                this.snSystem = model.snSystem;
                this.srcIP = model.srcIP;
                this.terminalInfoCollectTime = model.terminalInfoCollectTime;
                this.tunnelDisabledUntil = model.tunnelDisabledUntil;
                this.tunnelStatus = model.tunnelStatus;
                this.updateTime = model.updateTime;
                this.username = model.username;
                this.workshop = model.workshop;
            } 

            /**
             * <p>The status of the client. Valid values:</p>
             * <ul>
             * <li><strong>Online</strong>: Online.</li>
             * <li><strong>Offline</strong>: Offline.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Online</p>
             */
            public Builder appStatus(String appStatus) {
                this.appStatus = appStatus;
                return this;
            }

            /**
             * <p>The client version.</p>
             * 
             * <strong>example:</strong>
             * <p>2.2.0</p>
             */
            public Builder appVersion(String appVersion) {
                this.appVersion = appVersion;
                return this;
            }

            /**
             * <p>The passwordless logon status of the device. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder autoLoginStatus(String autoLoginStatus) {
                this.autoLoginStatus = autoLoginStatus;
                return this;
            }

            /**
             * <p>The battery health percentage.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder batteryHealthPercentage(Integer batteryHealthPercentage) {
                this.batteryHealthPercentage = batteryHealthPercentage;
                return this;
            }

            /**
             * <p>The remaining battery percentage.</p>
             * 
             * <strong>example:</strong>
             * <p>90</p>
             */
            public Builder batteryRemainingPercentage(Integer batteryRemainingPercentage) {
                this.batteryRemainingPercentage = batteryRemainingPercentage;
                return this;
            }

            /**
             * <p>The CPU model of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>Apple M1</p>
             */
            public Builder CPU(String CPU) {
                this.CPU = CPU;
                return this;
            }

            /**
             * <p>The city to which the public IP address belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Hangzhou City</p>
             */
            public Builder city(String city) {
                this.city = city;
                return this;
            }

            /**
             * <p>The city in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Beijing City</p>
             */
            public Builder cityEn(String cityEn) {
                this.cityEn = cityEn;
                return this;
            }

            /**
             * <p>The city in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>北京市</p>
             */
            public Builder cityZh(String cityZh) {
                this.cityZh = cityZh;
                return this;
            }

            /**
             * <p>The continent to which the public IP address belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia</p>
             */
            public Builder continent(String continent) {
                this.continent = continent;
                return this;
            }

            /**
             * <p>The continent in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia</p>
             */
            public Builder continentEn(String continentEn) {
                this.continentEn = continentEn;
                return this;
            }

            /**
             * <p>The continent in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>亚洲</p>
             */
            public Builder continentZh(String continentZh) {
                this.continentZh = continentZh;
                return this;
            }

            /**
             * <p>The country to which the public IP address belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>China</p>
             */
            public Builder country(String country) {
                this.country = country;
                return this;
            }

            /**
             * <p>The country in English.</p>
             * 
             * <strong>example:</strong>
             * <p>China</p>
             */
            public Builder countryEn(String countryEn) {
                this.countryEn = countryEn;
                return this;
            }

            /**
             * <p>The country in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>中国</p>
             */
            public Builder countryZh(String countryZh) {
                this.countryZh = countryZh;
                return this;
            }

            /**
             * <p>The registration time of the endpoint device. Format: YYYY-MM-DD HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-05-16 17:18:46</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The department to which the user belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Testing Department</p>
             */
            public Builder department(String department) {
                this.department = department;
                return this;
            }

            /**
             * <p>The ownership of the endpoint device. Valid values:</p>
             * <ul>
             * <li><strong>Personal</strong>: Personal device.</li>
             * <li><strong>Company</strong>: Corporate device.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Company</p>
             */
            public Builder deviceBelong(String deviceBelong) {
                this.deviceBelong = deviceBelong;
                return this;
            }

            /**
             * <p>The model of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>MacBookPro17,1</p>
             */
            public Builder deviceModel(String deviceModel) {
                this.deviceModel = deviceModel;
                return this;
            }

            /**
             * <p>The status of the endpoint device. Valid values:</p>
             * <ul>
             * <li><strong>Online</strong>: Online.</li>
             * <li><strong>Offline</strong>: Offline.</li>
             * <li><strong>LongTermOffline</strong>: Long-term offline.</li>
             * <li><strong>Locked</strong>: Locked.</li>
             * <li><strong>Lost</strong>: Lost.</li>
             * <li><strong>Unbound</strong>: Unbound.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Online</p>
             */
            public Builder deviceStatus(String deviceStatus) {
                this.deviceStatus = deviceStatus;
                return this;
            }

            /**
             * <p>The ID of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>36efa42d-2c32-c4dc-e3fc-8541e33a****</p>
             */
            public Builder deviceTag(String deviceTag) {
                this.deviceTag = deviceTag;
                return this;
            }

            /**
             * <p>The operating system type of the endpoint device. Valid values:</p>
             * <ul>
             * <li><strong>Windows</strong>: Windows.</li>
             * <li><strong>macOS</strong>: macOS.</li>
             * <li><strong>Linux</strong>: Linux.</li>
             * <li><strong>Android</strong>: Android.</li>
             * <li><strong>iOS</strong>: iOS.</li>
             * <li><strong>Windows_Wuying</strong>: WUYING Workspace.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Windows</p>
             */
            public Builder deviceType(String deviceType) {
                this.deviceType = deviceType;
                return this;
            }

            /**
             * <p>The operating system version of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>3.5.1</p>
             */
            public Builder deviceVersion(String deviceVersion) {
                this.deviceVersion = deviceVersion;
                return this;
            }

            /**
             * <p>The disk model of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>APPLE SSD AP0512Q Media</p>
             */
            public Builder disk(String disk) {
                this.disk = disk;
                return this;
            }

            /**
             * <p>The available disk space, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder diskAvailable(Integer diskAvailable) {
                this.diskAvailable = diskAvailable;
                return this;
            }

            /**
             * <p>The disk encryption status of the endpoint device. Valid values: Unsupported (encryption is not supported), Unencrypted (not encrypted), Encrypting (encrypting), Encrypted (encrypted), and EncryptFailed (encryption failed). Unreported, null, and unknown statuses are uniformly returned as Unencrypted.</p>
             * 
             * <strong>example:</strong>
             * <p>Unsupported</p>
             */
            public Builder diskEncryptStatus(String diskEncryptStatus) {
                this.diskEncryptStatus = diskEncryptStatus;
                return this;
            }

            /**
             * <p>The reason why disk encryption failed or is not supported on the user terminal device. This reason is returned only when DiskEncryptStatus is Unsupported or EncryptFailed. An empty string is returned for other statuses. Maximum length: 512 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>The current operating system version does not support BitLocker</p>
             */
            public Builder diskEncryptStatusReason(String diskEncryptStatusReason) {
                this.diskEncryptStatusReason = diskEncryptStatusReason;
                return this;
            }

            /**
             * <p>The used disk space, in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>103</p>
             */
            public Builder diskUsed(Integer diskUsed) {
                this.diskUsed = diskUsed;
                return this;
            }

            /**
             * <p>The office data protection status. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
             * <li><strong>Unauthorized</strong>: Unauthorized.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Unauthorized</p>
             */
            public Builder dlpStatus(String dlpStatus) {
                this.dlpStatus = dlpStatus;
                return this;
            }

            /**
             * <p>The anti-intrusion status. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder edrStatus(String edrStatus) {
                this.edrStatus = edrStatus;
                return this;
            }

            /**
             * <p>The list of graphics adapters for the user terminal device. Each element represents a graphics adapter. This field may not be returned if graphics adapter information is not reported.</p>
             */
            public Builder graphicsAdapterInfo(java.util.List<GraphicsAdapterInfo> graphicsAdapterInfo) {
                this.graphicsAdapterInfo = graphicsAdapterInfo;
                return this;
            }

            /**
             * <p>The collection of historical users of the endpoint device.</p>
             */
            public Builder historyUsers(java.util.List<HistoryUsers> historyUsers) {
                this.historyUsers = historyUsers;
                return this;
            }

            /**
             * <p>The name of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>win10-64bit</p>
             */
            public Builder hostname(String hostname) {
                this.hostname = hostname;
                return this;
            }

            /**
             * <p>The Internet access status. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Disabled</p>
             */
            public Builder iaStatus(String iaStatus) {
                this.iaStatus = iaStatus;
                return this;
            }

            /**
             * <p>The internal IP address of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>172.16.XX.XX</p>
             */
            public Builder innerIP(String innerIP) {
                this.innerIP = innerIP;
                return this;
            }

            /**
             * <p>Indicates whether the terminal is joined to an Active Directory (AD) domain.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder joinAdDomain(Boolean joinAdDomain) {
                this.joinAdDomain = joinAdDomain;
                return this;
            }

            /**
             * <p>The MAC address of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>48:9e:XX:XX:02:80</p>
             */
            public Builder mac(String mac) {
                this.mac = mac;
                return this;
            }

            /**
             * <p>The IDs of the matched device groups.</p>
             */
            public Builder matchDeviceGroupIds(java.util.List<String> matchDeviceGroupIds) {
                this.matchDeviceGroupIds = matchDeviceGroupIds;
                return this;
            }

            /**
             * <p>The memory capacity of the endpoint device. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>16</p>
             */
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The network access control status. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Unprovisioned</p>
             */
            public Builder nacStatus(String nacStatus) {
                this.nacStatus = nacStatus;
                return this;
            }

            /**
             * <p>The list of network interfaces of the endpoint device.</p>
             */
            public Builder netInterfaceInfo(java.util.List<NetInterfaceInfo> netInterfaceInfo) {
                this.netInterfaceInfo = netInterfaceInfo;
                return this;
            }

            /**
             * <p>The internal network access status. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled.</li>
             * <li><strong>Disabled</strong>: Disabled.</li>
             * <li><strong>Unprovisioned</strong>: Unprovisioned.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder paStatus(String paStatus) {
                this.paStatus = paStatus;
                return this;
            }

            /**
             * <p>The list of processes running on the terminal.</p>
             */
            public Builder processes(java.util.List<Processes> processes) {
                this.processes = processes;
                return this;
            }

            /**
             * <p>The province to which the public IP address belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>Zhejiang</p>
             */
            public Builder province(String province) {
                this.province = province;
                return this;
            }

            /**
             * <p>The province in English.</p>
             * 
             * <strong>example:</strong>
             * <p>Beijing</p>
             */
            public Builder provinceEn(String provinceEn) {
                this.provinceEn = provinceEn;
                return this;
            }

            /**
             * <p>The province in Chinese.</p>
             * 
             * <strong>example:</strong>
             * <p>北京市</p>
             */
            public Builder provinceZh(String provinceZh) {
                this.provinceZh = provinceZh;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>su_e8f218fb171edd167c2ad917d21f53148bdefc510ca1f3c3cc0249d3643d****</p>
             */
            public Builder saseUserId(String saseUserId) {
                this.saseUserId = saseUserId;
                return this;
            }

            /**
             * <p>Indicates whether sharing is enabled for the device. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Enabled.</li>
             * <li><strong>false</strong>: Disabled.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder sharingStatus(Boolean sharingStatus) {
                this.sharingStatus = sharingStatus;
                return this;
            }

            /**
             * <p>The serial number of the baseboard.</p>
             * 
             * <strong>example:</strong>
             * <p>PJGGU00WBD****</p>
             */
            public Builder snBaseBoard(String snBaseBoard) {
                this.snBaseBoard = snBaseBoard;
                return this;
            }

            /**
             * <p>The serial number of the BIOS.</p>
             * 
             * <strong>example:</strong>
             * <p>5CG003****</p>
             */
            public Builder snBios(String snBios) {
                this.snBios = snBios;
                return this;
            }

            /**
             * <p>The serial number of the hard disk.</p>
             * 
             * <strong>example:</strong>
             * <p>WD-WXR1A99A****</p>
             */
            public Builder snDiskDrive(String snDiskDrive) {
                this.snDiskDrive = snDiskDrive;
                return this;
            }

            /**
             * <p>The serial number of the processor.</p>
             * 
             * <strong>example:</strong>
             * <p>BFEBFBFF0008****</p>
             */
            public Builder snProcessor(String snProcessor) {
                this.snProcessor = snProcessor;
                return this;
            }

            /**
             * <p>The serial number of the system.</p>
             * 
             * <strong>example:</strong>
             * <p>KVN9C9****</p>
             */
            public Builder snSystem(String snSystem) {
                this.snSystem = snSystem;
                return this;
            }

            /**
             * <p>The logon IP address of the endpoint device.</p>
             * 
             * <strong>example:</strong>
             * <p>106.14.XX.XX</p>
             */
            public Builder srcIP(String srcIP) {
                this.srcIP = srcIP;
                return this;
            }

            /**
             * <p>The timestamp when the terminal process information was collected.</p>
             * 
             * <strong>example:</strong>
             * <p>1775096714</p>
             */
            public Builder terminalInfoCollectTime(Long terminalInfoCollectTime) {
                this.terminalInfoCollectTime = terminalInfoCollectTime;
                return this;
            }

            /**
             * <p>The expiration time for temporarily disabling network access control, represented as a UNIX timestamp in seconds. A value of 0 is returned if temporary disablement is not configured, is enabled in advance, or has expired.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder tunnelDisabledUntil(Long tunnelDisabledUntil) {
                this.tunnelDisabledUntil = tunnelDisabledUntil;
                return this;
            }

            /**
             * <p>The network access control configuration status of the user terminal device. This field only reflects the configuration and cannot be used to determine the actual connection status of the client. Network access control applies only to Windows, macOS, and Linux clients, and does not affect mobile devices. Valid values:</p>
             * <ul>
             * <li><strong>Enabled</strong>: Enabled. The terminal connects according to the original policy.</li>
             * <li><strong>Disabled</strong>: Temporarily disabled. It will be automatically enabled after expiration.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Enabled</p>
             */
            public Builder tunnelStatus(String tunnelStatus) {
                this.tunnelStatus = tunnelStatus;
                return this;
            }

            /**
             * <p>The last online time of the endpoint device. Format: YYYY-MM-DD HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-08-24 19:04:42</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            /**
             * <p>The username.</p>
             * 
             * <strong>example:</strong>
             * <p>Mr. Wang</p>
             */
            public Builder username(String username) {
                this.username = username;
                return this;
            }

            /**
             * <p>The name of the office area.</p>
             * 
             * <strong>example:</strong>
             * <p>Test office area</p>
             */
            public Builder workshop(String workshop) {
                this.workshop = workshop;
                return this;
            }

            public Device build() {
                return new Device(this);
            } 

        } 

    }
}
