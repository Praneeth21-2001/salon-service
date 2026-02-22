import { Menu as MenuIcon, NotificationsActive } from '@mui/icons-material'
import { Badge, Drawer, IconButton } from '@mui/material'
import React, { useState } from 'react'

const Navbar = ({ DrawerList }) => {
  const [open, setOpen] = useState(false);
  
  const toggleDrawer = (open) => () => {
    setOpen(open);  // ✅ Clear boolean passing
  };

  return (
    <div className='h-[10vh] flex items-center justify-between px-5 border-b'>
      <div className='flex items-center gap-3'>
        <IconButton onClick={toggleDrawer(true)}>
          <MenuIcon color='primary'/>
        </IconButton>
        <h1 className='text-xl cursor-pointer font-bold'>Salon Booking</h1>
      </div>

      <IconButton>
        <Badge color='secondary'>
          <NotificationsActive color='primary'/>
        </Badge>
      </IconButton>

      <Drawer 
        anchor="left"
        open={open} 
        onClose={toggleDrawer(false)}
      >
        <DrawerList toggleDrawer={toggleDrawer} />
      </Drawer>
    </div>
  )
}

export default Navbar
